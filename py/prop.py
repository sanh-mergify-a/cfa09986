class U:
    @property
    def role(self):
        log("read")
        return self._r

    @role.setter
    def role(self, v):
        require_admin()
        self._r = v
