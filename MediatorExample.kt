class Field(private val changed: () -> Unit) {
    var value = ""
        private set
    fun edit(text: String) {
        value = text
        changed()
    }
}

class Dialog {
    val name = Field(::refresh)
    val email = Field(::refresh)
    var submitEnabled = false
        private set

    private fun refresh() { submitEnabled = name.value.isNotEmpty() && email.value.isNotEmpty() }
}

fun main() {
    val dialog = Dialog()
    dialog.name.edit("Ada")
    dialog.email.edit("ada@example.com")
    println(dialog.submitEnabled)
}
