"""Content check mirroring ContentAudit + unit tests. Usage: python3 academy/tools/check_level.py academy/src/main/assets <level>"""
import json, re, sys
root, lv = sys.argv[1], int(sys.argv[2])
REQ = ["Introduction","Learning objectives","The fundamental idea","First-principles breakdown","Definitions","Detailed explanation","Real-world examples","Business applications","Diagram","Common misconceptions","Practical examples","Case-study connection","Critical-thinking questions","Key takeaways","Further reading","Practical assignment"]
SK = ["observation","questioning","evidence","reasoning","assumptions","biases","contradictions","conclusions"]
COMP = None
gl = {g["id"] for g in json.load(open(f"{root}/content/glossary.json"))}
sims = {s["id"] for s in json.load(open(f"{root}/content/simulations.json"))}
tw = 0; bad = 0; ids = set()
def err(*a):
    global bad; bad += 1; print("  !!", *a)
for ch in range(1, 11):
    base = f"{root}/content/level{lv:02d}/ch{ch:02d}"
    try: md = open(base + ".md").read(); j = json.load(open(base + ".json"))
    except FileNotFoundError: print(f"ch{ch:02d} MISSING"); bad += 1; continue
    lessons = re.split(r'^=== LESSON ', md, flags=re.M)[1:]
    words = []
    for l in lessons:
        secs = re.findall(r'^## (.+)$', l, flags=re.M)
        body = l.split('\n', 1)[1]
        w = sum(len(x.split()) for x in re.split(r'^## .+$', body, flags=re.M)[1:]); words.append(w); tw += w  # same count as Lesson.words
        if secs != REQ: err(ch, "sections", [s for s in REQ if s not in secs], [s for s in secs if s not in REQ])
        if w < 700: err(ch, "lesson short", w)
        for part in re.split(r'^## .+$', body, flags=re.M)[1:]:
            if not part.strip(): err(ch, "empty section")
    if len(lessons) < 2: err(ch, "lessons", len(lessons))
    if len(j.get("intro", "").split()) < 60: err(ch, "intro")
    if not 5 <= len(j.get("objectives", [])) <= 8: err(ch, "objectives")
    if len(j.get("inquiry", [])) < 10: err(ch, "inquiry", len(j.get("inquiry", [])))
    cases = ([j["case"]] if "case" in j else []) + j.get("cases", [])
    if len(cases) < 2: err(ch, "cases")
    for c in cases:
        if len(c["body"]) <= 500 or len(c["body"].split()) < 150 or len(c["questions"]) < 2 or not c.get("sources"): err(ch, "case weak", c["title"])
    asg = ([j["assignment"]] if "assignment" in j else []) + j.get("assignments", [])
    if len(asg) < 2: err(ch, "assignments")
    for a in asg:
        if len(a["rubric"]) < 3 or not a.get("model"): err(ch, "assignment weak", a["title"])
    pr = j.get("practice", [])
    sk = {s for p in pr for s in p["skills"]}
    if len(pr) < 3 or not set(SK) <= sk: err(ch, "practice skills missing", set(SK) - sk)
    for p in pr:
        if not p.get("model"): err(ch, "practice model")
        for s in p["skills"]:
            if s not in SK: err(ch, "bad skill", s)
    qs = j["questions"]; types = {q["type"] for q in qs}
    if len(qs) < 8 or not ({"mcq","tf"} & types) or "written" not in types or not ({"scenario","numeric"} & types) or len(types) < 4: err(ch, "assessment types", types, len(qs))
    if sum(q["type"] != "written" for q in qs) < 3: err(ch, "objective < 3")
    for q in qs:
        if q["id"] in ids: err("dup id", q["id"])
        ids.add(q["id"])
        if not q["id"].startswith(f"{lv}."): err("id prefix", q["id"])
        if not (q.get("explanation") or q.get("model")): err("no explanation", q["id"])
        if q.get("lesson", 1) > len(lessons): err("lesson ref", q["id"])
        if q.get("competency") not in ("STRATEGY","FINANCE","MARKETING","SALES","COMMUNICATION","LEADERSHIP","PROBLEM_SOLVING","DECISION_MAKING","CREATIVITY","RISK"): err("competency", q["id"], q.get("competency"))
        t = q["type"]
        if t in ("mcq","scenario") and not (0 <= q["answer"] < len(q["options"]) and len(q["options"]) >= 3): err("answer", q["id"])
        if t == "tf" and not isinstance(q["answer"], bool): err("tf", q["id"])
        if t == "match" and len(q["pairs"]) < 3: err("match", q["id"])
        if t == "order" and len(q["items"]) < 3: err("order", q["id"])
        if t == "fill" and not q["accept"]: err("fill", q["id"])
        if t == "numeric" and not isinstance(q["answer"], (int, float)): err("numeric", q["id"])
        if t == "written" and not (q["rubric"] and q["model"]): err("written", q["id"])
    s = j["socratic"]; nodes = s["nodes"]
    if s["start"] not in nodes: err("socratic start")
    for k, n in nodes.items():
        for nx in n["next"]:
            if nx["to"] not in nodes: err("socratic", k, nx)
    if not any(not n["next"] for n in nodes.values()): err("socratic no end")
    if j["simulation"] not in sims: err("sim", j["simulation"])
    for c in j["concepts"]:
        if c not in gl: err("concept", c)
    print(f"ch{ch:02d}: lessons {words} | q {len(qs)} {sorted(types)} | cases {len(cases)} | asg {len(asg)} | inq {len(j.get('inquiry',[]))} | practice {len(pr)}")
print("total lesson words", tw, "| problems", bad)
