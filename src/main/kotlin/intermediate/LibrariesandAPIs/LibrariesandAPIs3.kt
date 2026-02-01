package intermediate.LibrariesandAPIs

@OptIn(ExperimentalStdlibApi::class)
fun main() {
    val rawData = "4a 6e 64 72 65 77"
    val bytes = rawData.hexToByteArray()
    val text = bytes.decodeToString()
    println(text)
}