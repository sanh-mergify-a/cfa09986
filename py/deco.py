import app

@app.route("/a")
@cached
def a():
    return 1
