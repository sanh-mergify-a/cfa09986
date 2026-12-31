class A {
  @Get("a")
  @Timed
  void a() { x(); }

  void f(int i) { raw(i + 1); }

  void f(String s) { raw(s); }
}
