fun main() {
    val input = readLine()
    if (input.isNullOrBlank()) {
        println("Ввод пустой")
        return
    }

    val words = input.split(" ").map { it.trim() }.filter { it.isNotBlank() }

    if (words.isEmpty()) {
        println("Нет подходящих слов")
        return
    }

    val groupedWords = groupWordsBySameLetters(words)

    println("Результат: ")
    for (i in groupedWords){
        println(i)
    }
}

fun groupWordsBySameLetters(words: List<String>): List<List<String>> {
    val groups = mutableMapOf<String, MutableList<String>>()

    for (word in words) {
        val key = word.toCharArray().sorted().joinToString("")


        if (!groups.containsKey(key)) {
            groups[key] = mutableListOf()
        }
        groups[key]?.add(word)
    }

    return groups.values.toList()
}