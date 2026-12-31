if FAST:
    def h(x):
        return x
else:
    def h(x):
        guard(x)
        return x + 1

def z():
    pass
