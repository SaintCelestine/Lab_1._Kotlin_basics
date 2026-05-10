fun generateGreeting(name: String?): String {
    // TODO: Обробіть null та порожній рядок. Значення за замовчуванням - "Guest".
    val finalName = name?.takeIf { it.isNotEmpty() } ?: "Guest"

    return "Welcome, $finalName!"
}