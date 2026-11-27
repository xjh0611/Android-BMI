"""SQL semantic checks against CREATE statements extracted from the delivered Java.
Runs desktop Python SQLite, not Android SQLiteOpenHelper or the Android UI.
"""
from pathlib import Path
import hashlib
import json
import sqlite3

ROOT = Path(__file__).resolve().parent.parent
fixtures = json.loads((ROOT / "verification/sql-fixtures.json").read_text(encoding="utf-8"))
for fixture in fixtures.values():
    assert hashlib.sha256((ROOT / fixture["source"]).read_bytes()).hexdigest() == fixture["sha256"], \
        "Source changed; regenerate extracted SQL fixtures before testing."

db = sqlite3.connect(":memory:")
for fixture in fixtures.values():
    db.execute(fixture["create_sql"])
checks = []


def check(result, name):
    assert result, name
    checks.append(name)


def add(owner, day, title, cents):
    return db.execute("INSERT INTO records(owner,day,title,amount_cents) VALUES(?,?,?,?)",
                      (owner, day, title, cents)).lastrowid


def month_rows(owner, keyword=""):
    keyword = "%" + keyword.replace("!", "!!").replace("%", "!%").replace("_", "!_") + "%"
    return db.execute(
        "SELECT _id,title,amount_cents FROM records "
        "WHERE owner=? AND day>=? AND day<? AND title LIKE ? ESCAPE '!' "
        "ORDER BY day DESC,_id DESC",
        (owner, "2026-11-01", "2026-12-01", keyword)).fetchall()


lunch = add("user1", "2026-11-10", "Lunch", 2550)
bus = add("user1", "2026-11-10", "Bus", 800)
check(len(month_rows("user1")) == 2, "Same day allows two independent records")
check(sum(x[2] for x in month_rows("user1")) == 3350, "Integer-cent sum is 33.50")
add("user2", "2026-11-10", "Book", 4000)
check(len(month_rows("user2")) == 1, "User filter isolates users")
changed = db.execute("UPDATE records SET amount_cents=? WHERE _id=? AND owner=?",
                     (9999, lunch, "user2")).rowcount
check(changed == 0, "Wrong owner cannot update another user's record")
db.execute("UPDATE records SET amount_cents=? WHERE _id=? AND owner=?", (3000, lunch, "user1"))
check(len(month_rows("user1")) == 2 and sum(x[2] for x in month_rows("user1")) == 3800,
      "Editing changes the original ID, not the row count")
add("user1", "2026-10-31", "October", 100)
add("user1", "2026-12-01", "December", 100)
check(len(month_rows("user1")) == 2, "Month query excludes both adjacent months")
add("user1", "2026-11-11", "100%_meal!", 100)
check(len(month_rows("user1", "%_")) == 1, "LIKE wildcard characters are matched literally")
check(month_rows("user1", "' OR 1=1 --") == [], "Search input is bound as data")
db.execute("DELETE FROM records WHERE _id=? AND owner=?", (bus, "user1"))
check(all(x[0] != bus for x in month_rows("user1")), "Delete targets the selected stable ID")
for day, cents in [(1, 1500), (8, 2200), (15, 1800), (22, 3200)]:
    add("DEMO", "2026-11-%02d" % day, "DEMO", cents)
check(len(month_rows("DEMO")) == 4, "Four demo dates in one calendar month")
db.commit()
before = db.execute("SELECT COUNT(*) FROM records").fetchone()[0]
try:
    with db:
        add("user1", "2026-11-20", "rollback", 100)
        add("user1", "2026-11-20", "invalid zero", 0)
except sqlite3.IntegrityError:
    pass
check(db.execute("SELECT COUNT(*) FROM records").fetchone()[0] == before,
      "A failed transaction does not leave its earlier insertion")

for bmi in [22.2, 22.8]:
    db.execute("INSERT OR REPLACE INTO bmi_records "
               "(record_date,bmi,age,gender,height_cm,weight_kg,is_demo) VALUES(?,?,?,?,?,?,?)",
               ("2026-11-10", bmi, 21, "Male", 175, 68, 0))
check(db.execute("SELECT COUNT(*),MAX(bmi) FROM bmi_records").fetchone() == (1, 22.8),
      "Single-user daily BMI keeps the latest value")


def save_daily(user, day, value):
    with db:
        count = db.execute("UPDATE daily_values SET value=? WHERE user_id=? AND record_date=?",
                           (value, user, day)).rowcount
        if count == 0:
            db.execute("INSERT INTO daily_values(user_id,record_date,value) VALUES(?,?,?)",
                       (user, day, value))


save_daily("user1", "2026-11-10", 22.2)
save_daily("user2", "2026-11-10", 25.0)
save_daily("user1", "2026-11-10", 22.8)
check(db.execute("SELECT COUNT(*) FROM daily_values").fetchone()[0] == 2,
      "Composite daily key keeps both users")
check(db.execute("SELECT value FROM daily_values WHERE user_id=?", ("user1",)).fetchone()[0] == 22.8,
      "Composite-key save updates the chosen user's value")
check(db.execute("SELECT value FROM daily_values WHERE user_id=?", ("user2",)).fetchone()[0] == 25.0,
      "Updating one user leaves the other user's daily value unchanged")
print(json.dumps({"passed": len(checks), "checks": checks,
                  "scope": "Desktop SQLite semantics; not Android integration."},
                 ensure_ascii=False, indent=2))
db.close()
