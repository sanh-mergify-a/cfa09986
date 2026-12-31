import app

@app.route("/a")
@login_required
def a():
    return 1
