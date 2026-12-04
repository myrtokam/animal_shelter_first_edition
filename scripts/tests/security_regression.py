import urllib.request
import urllib.error
import http.cookiejar
import json
import getpass

BASE = "http://localhost:8080"

policy = http.cookiejar.DefaultCookiePolicy(
    secure_protocols=("https", "wss", "http")
)
cookies = http.cookiejar.CookieJar(policy=policy)

client = urllib.request.build_opener(
    urllib.request.HTTPCookieProcessor(cookies)
)

def request(path, method="GET", data=None, token=None):
    headers = {"Content-Type": "application/json"}
    if token is not None:
        headers["X-CSRF-TOKEN"] = token

    body = json.dumps(data).encode() if data is not None else None

    req = urllib.request.Request(
        BASE + path,
        data=body,
        headers=headers,
        method=method
    )

    try:
        with client.open(req, timeout=10) as r:
            return r.status, r.read()
    except urllib.error.HTTPError as e:
        return e.code, e.read()

results = []

def test(name, actual, expected):
    passed = actual == expected
    results.append(passed)
    result = "PASS" if passed else "FAIL"
    print(f"[{result}] {name}: HTTP {actual} (expected {expected})")

print("\n=== OKAPI SECURITY TESTS ===\n")

status, _ = request("/api/records")
test("Unauthenticated access", status, 401)

status, body = request("/api/csrf")
test("CSRF endpoint", status, 200)

if status != 200:
    raise SystemExit("Cannot obtain CSRF token.")

token = json.loads(body)["csrf"]

email = input("Admin email: ").strip()
password = getpass.getpass("Admin password: ")

status, body = request(
    "/api/login", "POST",
    {"email": email, "password": password},
    token
)

del password

test("Administrator login", status, 200)

if status != 200:
    raise SystemExit("Login failed. Tests stopped.")

status, body = request("/api/me")
test("Authenticated session", status, 200)

if status != 200:
    raise SystemExit("Session failed. Tests stopped.")

token = json.loads(body)["csrf"]

status, _ = request("/api/records")
test("Authenticated read access", status, 200)

status, _ = request("/api/records", "POST", {})
test("Missing CSRF token", status, 403)

status, _ = request(
    "/api/records", "POST", {}, "invalid-token"
)
test("Invalid CSRF token", status, 403)

status, _ = request(
    "/api/records", "POST",
    {"module": "INVALID_TEST_MODULE", "values": {}},
    token
)
test("Valid CSRF and invalid payload", status, 400)

status, _ = request("/api/logout", "POST", {}, token)
test("Logout", status, 200)

status, _ = request("/api/me")
test("Access after logout", status, 401)

print("\n=== FINAL RESULTS ===")
print(f"Passed: {sum(results)}/{len(results)}")
print(f"Failed: {len(results)-sum(results)}")
