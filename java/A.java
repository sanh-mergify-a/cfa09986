class A {
  @Get("a")
  void a() { x(); }

  void f(int i) { raw(i); }

  void f(String s) { raw(s); }
}
