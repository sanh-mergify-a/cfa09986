class A {
  @Get("a")
  @PreAuthorize("admin")
  void a() { x(); }

  void f(int i) { raw(i); }

  void f(String s) { raw(escape(s)); }
}
