import kotlinx.coroutines.*

fun main() = runBlocking {
    println("Iniciando cocina inteligente...")

    val cocinaScope = CoroutineScope(Dispatchers.Default)

    val arroz = cocinaScope.launch {
        delay(2000)
        println("Arroz listo")
    }

    val papas = cocinaScope.launch {
        delay(1500)
        println("Papas listas")
    }

    val jugo = cocinaScope.launch {
        delay(1000)
        println("Jugo listo")
    }

    println("Preparando la mesa...")

    joinAll(arroz, papas, jugo)
    //Cada una
    //arroz.join()
    //papas.join()
    //jugo.join()

    println("Cocina completa")
}
