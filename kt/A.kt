class A {
  @Get("a")
  fun a() = 1

  fun f(i: Int) = raw(i)
  fun f(s: String) = raw(s)
}
