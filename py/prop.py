class U:
    @property
    def role(self):
        return self._r

    @role.setter
    def role(self, v):
        require_admin()
        self._r = v
