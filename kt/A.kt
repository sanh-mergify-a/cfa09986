class A {
  @Get("a")
  @Secured("admin")
  fun a() = 1

  fun f(i: Int) = raw(i)
  fun f(s: String) = raw(escape(s))
}
