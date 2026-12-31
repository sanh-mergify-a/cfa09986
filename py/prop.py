class U:
    @property
    def role(self):
        log("read")
        return self._r

    @role.setter
    def role(self, v):
        self._r = v
