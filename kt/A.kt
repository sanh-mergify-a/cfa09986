class A {
  @Get("a")
  @Timed
  fun a() = 1

  fun f(i: Int) = raw(i + 1)
  fun f(s: String) = raw(s)
}
