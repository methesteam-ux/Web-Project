"""요구사항_명세.md -> 레시피공유사이트_명세서.xlsx

명세 md를 고친 뒤 저장소 맨 위 폴더에서 실행합니다. (필요: pip install openpyxl)
    python guides/make_spec_xlsx.py
    python guides/make_spec_xlsx.py --dry-run     (xlsx를 만들지 않고 읽은 결과만 확인)

md의 형식(제목 번호, '### ID 이름', 2칸 표, '**요구사항 상세**')을 바꾸면 이 스크립트도 같이 고칩니다.
"""
import math
import re
import sys

PREFIX = {
    "User": "회원(USER)", "Recipe": "레시피(RECIPE)", "Cmt": "댓글(CMT)",
    "Like": "좋아요(LIKE)", "Notice": "공지(NOTICE)", "Admin": "관리자(ADMIN)",
}


def clean(s):
    s = s.replace("<br>", "\n").replace("**", "").replace("`", "")
    s = re.sub(r"\[([^\]]+)\]\((https?://[^)]+)\)", r"\1", s)  # [텍스트](링크) -> 텍스트
    return s.strip()


def cells(line):
    return [clean(c) for c in line.strip().strip("|").split("|")]


def is_sep(line):
    return re.fullmatch(r"\|?(\s*:?-+:?\s*\|)+\s*:?-*:?\s*\|?", line.strip()) is not None


def parse(md):
    lines = md.splitlines()
    data = {"history": [], "definition": [], "func": [], "nonfunc": [], "spec": []}
    part = None          # history / def / func / nonfunc / spec
    cur_title = None     # 현재 소제목 블록 목록
    block = None
    in_detail = False

    def close_block():
        nonlocal block, in_detail
        if block is not None:
            block["detail"] = "\n".join(block["detail"]).strip()
        block = None
        in_detail = False

    for line in lines:
        s = line.rstrip()
        if s.startswith("## 수정이력관리"):
            part = "history"; continue
        if s.startswith("## 이 문서에서 쓰는 말"):
            part = None; continue
        if s.startswith("# 1. 요구사항 정의"):
            part = "def"; continue
        if s.startswith("# 2. 요구사항명세 - 기능"):
            close_block(); part = "func"; continue
        if s.startswith("# 3. 요구사항명세 - 비기능"):
            close_block(); part = "nonfunc"; continue
        if s.startswith("# 4. 기능명세서"):
            close_block(); part = "spec"; continue
        if s.startswith("# 부록"):
            close_block(); part = None; continue
        if part is None:
            continue

        if part == "history":
            if s.startswith("|") and not is_sep(s):
                c = cells(s)
                if c[0] != "버전":
                    data["history"].append(c)
            continue

        if part == "def":
            if s.startswith("|") and not is_sep(s):
                c = cells(s)
                if c[0] in ("기능 요구사항", "비기능 요구사항"):
                    data["definition"].append(c)
            continue

        target = data[part]
        m = re.match(r"^## (\d+)\.(\d+) (.+)$", s)
        if m:
            close_block()
            num = f"{int(m.group(1)) - 1}.{m.group(2)}"
            cur_title = {"title": f"{num} {m.group(3)}", "blocks": []}
            target.append(cur_title)
            continue
        if s.startswith("## "):          # 4장의 '## 기능 목록' 같은 것
            close_block(); cur_title = None; continue

        m = re.match(r"^### (\S+) (.+)$", s)
        if m and cur_title is not None:
            close_block()
            bid, name = m.group(1), m.group(2)
            mo = re.search(r" - (미구현\(선택\)|선택)$", name)   # 선택 기능 표시 (v1.6부터 "미구현(선택)")
            optional = mo.group(1) if mo else None
            name = name[:mo.start()] if mo else name
            block = {"id": bid, "name": name, "rows": {}, "detail": [], "optional": optional}
            if part in ("func", "nonfunc"):
                block["rows"]["요구사항분류"] = PREFIX.get(bid.split("-")[0], "")
                in_detail = optional   # 선택 기능은 표 없이 바로 상세
            cur_title["blocks"].append(block)
            continue

        if block is None:
            continue
        if s == "---":
            close_block(); continue
        if s.strip() == "**요구사항 상세**":
            in_detail = True; continue

        if not in_detail and s.startswith("|"):
            if is_sep(s):
                continue
            c = cells(s)
            if len(c) >= 2:
                block["rows"][c[0]] = c[1]
            continue

        if in_detail:
            if not s.strip():
                continue
            st = s.strip()
            indent = len(s) - len(s.lstrip())
            if st.startswith("|"):
                if is_sep(st):
                    continue
                block["detail"].append("    " + " | ".join(cells(st)))
            elif st.startswith("- "):
                mark = "•" if indent == 0 else "-"
                block["detail"].append(("  " * (indent // 2)) + f"{mark} " + clean(st[2:]))
            else:
                block["detail"].append(clean(st))
    close_block()
    return data


# ---------------------------------------------------------------- xlsx
def build(data, out):
    from openpyxl import Workbook
    from openpyxl.styles import Alignment, Border, Font, PatternFill, Side

    FONT = "맑은 고딕"
    thin = Side(style="thin", color="999999")
    BORDER = Border(left=thin, right=thin, top=thin, bottom=thin)
    HEAD_FILL = PatternFill("solid", fgColor="D9E1F2")
    KEY_FILL = PatternFill("solid", fgColor="F2F2F2")
    WRAP = Alignment(wrap_text=True, vertical="top")
    CENTER = Alignment(horizontal="center", vertical="center", wrap_text=True)

    def put(ws, r, c, v, bold=False, fill=None, align=WRAP, size=10):
        cell = ws.cell(row=r, column=c, value=v)
        cell.font = Font(name=FONT, size=size, bold=bold)
        cell.alignment = align
        cell.border = BORDER
        if fill:
            cell.fill = fill
        return cell

    def height(text, width_chars):
        n = 0
        for ln in str(text).split("\n"):
            w = sum(2 if ord(ch) > 0x2E80 else 1 for ch in ln)
            n += max(1, math.ceil(w / width_chars))
        return max(18, n * 15 + 3)

    def title(ws, text, ncol):
        ws.cell(row=1, column=1, value=text).font = Font(name=FONT, size=14, bold=True)
        ws.merge_cells(start_row=1, start_column=1, end_row=1, end_column=ncol)
        ws.row_dimensions[1].height = 24

    wb = Workbook()

    # 1) 수정이력관리
    ws = wb.active
    ws.title = "수정이력관리"
    title(ws, "수정이력관리", 4)
    for i, h in enumerate(["버전", "날짜", "내용", "작성자"], 1):
        put(ws, 3, i, h, bold=True, fill=HEAD_FILL, align=CENTER)
    for r, row in enumerate(data["history"], 4):
        for i, v in enumerate(row[:4], 1):
            put(ws, r, i, v, align=CENTER if i != 3 else WRAP)
        ws.row_dimensions[r].height = height(row[2], 70)
    for col, w in zip("ABCD", [8, 12, 70, 16]):
        ws.column_dimensions[col].width = w

    # 2) 요구사항정의
    ws = wb.create_sheet("요구사항정의")
    title(ws, "요구사항 정의", 5)
    for i, h in enumerate(["구분", "분류", "요구사항ID", "요구사항명", "비고"], 1):
        put(ws, 3, i, h, bold=True, fill=HEAD_FILL, align=CENTER)
    for r, row in enumerate(data["definition"], 4):
        for i, v in enumerate(row[:5], 1):
            put(ws, r, i, v, align=WRAP if i == 4 else CENTER)
    for col, w in zip("ABCDE", [16, 18, 13, 52, 8]):
        ws.column_dimensions[col].width = w
    ws.freeze_panes = "A4"

    # 3) 4) 요구사항명세
    def spec_sheet(name, sheet_title, groups, kind):
        ws = wb.create_sheet(name)
        title(ws, sheet_title, 4)
        widths = [16, 22, 16, 60]
        for col, w in zip("ABCD", widths):
            ws.column_dimensions[col].width = w
        merged_w = sum(widths[1:]) - 2
        r = 3
        for g in groups:
            c = ws.cell(row=r, column=1, value=g["title"])
            c.font = Font(name=FONT, size=12, bold=True)
            r += 1
            for b in g["blocks"]:
                if kind == "req":
                    label = "기능 요구사항" if name.endswith("기능") else "비기능 요구사항"
                    put(ws, r, 1, "요구사항분류", bold=True, fill=KEY_FILL)
                    put(ws, r, 2, b["rows"].get("요구사항분류", ""))
                    put(ws, r, 3, "요구사항명", bold=True, fill=KEY_FILL)
                    nm = b["name"] + (f" [{b['optional']}]" if b["optional"] else "")
                    put(ws, r, 4, nm)
                    r += 1
                    pairs = [("요구사항 ID", b["id"]), ("요구사항 상세", b["detail"])]
                else:
                    put(ws, r, 1, "기능분류", bold=True, fill=KEY_FILL)
                    put(ws, r, 2, b["rows"].get("기능분류", ""))
                    put(ws, r, 3, "기능명", bold=True, fill=KEY_FILL)
                    put(ws, r, 4, b["rows"].get("기능명", b["name"]))
                    r += 1
                    keys = ["기능 ID", "관련 요구사항 ID", "사용자", "사전 조건", "입력",
                            "처리 과정", "정상 결과", "예외 처리", "확인 필요·비고"]
                    pairs = [(k, b["rows"].get(k, "")) for k in keys]
                for k, v in pairs:
                    put(ws, r, 1, k, bold=True, fill=KEY_FILL)
                    put(ws, r, 2, v)
                    for cc in (3, 4):
                        put(ws, r, cc, None)
                    ws.merge_cells(start_row=r, start_column=2, end_row=r, end_column=4)
                    ws.row_dimensions[r].height = height(v, merged_w)
                    r += 1
                r += 1
            r += 1

    spec_sheet("요구사항명세-기능", "요구사항명세 - 기능", data["func"], "req")
    spec_sheet("요구사항명세-비기능", "요구사항명세 - 비기능", data["nonfunc"], "req")
    spec_sheet("기능명세서", "기능명세서", data["spec"], "spec")

    for w in wb.worksheets:
        w.sheet_view.showGridLines = False
        w.page_setup.orientation = "landscape"
        w.page_setup.fitToWidth = 1
        w.page_setup.fitToHeight = 0
        w.sheet_properties.pageSetUpPr.fitToPage = True
    wb.save(out)


MD_PATH = "docs/1_요구사항/요구사항_명세.md"
XLSX_PATH = "docs/1_요구사항/레시피공유사이트_명세서.xlsx"

if __name__ == "__main__":
    if hasattr(sys.stdout, "reconfigure"):
        sys.stdout.reconfigure(encoding="utf-8")
    with open(MD_PATH, encoding="utf-8") as f:
        d = parse(f.read())
    nb = lambda gs: sum(len(g["blocks"]) for g in gs)
    print("수정이력:", len(d["history"]), "줄")
    print("요구사항정의:", len(d["definition"]), "줄")
    print("요구사항명세-기능:", nb(d["func"]), "개")
    print("요구사항명세-비기능:", nb(d["nonfunc"]), "개")
    print("기능명세서:", nb(d["spec"]), "개")
    empty = [(b["id"], k) for g in d["spec"] for b in g["blocks"]
             for k in ["기능 ID", "사용자", "입력", "처리 과정", "정상 결과", "예외 처리", "확인 필요·비고"]
             if not b["rows"].get(k)]
    empty += [(b["id"], "요구사항 상세") for g in d["func"] + d["nonfunc"]
              for b in g["blocks"] if not b["detail"]]
    if empty:
        print("비어 있는 칸:", empty)
    if "--dry-run" not in sys.argv:
        build(d, XLSX_PATH)
        print("저장:", XLSX_PATH)
