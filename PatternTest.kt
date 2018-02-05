object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        val dialog = Dialog()
        dialog.email.edit("a@b")
        check(!dialog.submitEnabled)
        dialog.name.edit("Ada")
        check(dialog.submitEnabled)
        dialog.email.edit("")
        check(!dialog.submitEnabled)
        println("Tests passed")
    }
}
