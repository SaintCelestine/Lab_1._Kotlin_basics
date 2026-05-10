class Modifier(val id: String)
fun Box(modifier: Modifier): String = "Box with ${modifier.id}"
fun createBox(): String {
    val myModifier = Modifier("ID_1")
    return Box(myModifier)
}