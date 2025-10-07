data class Receta(
    val id: String,
    val observacion: String,
    val descripcion: String
) {
    fun habilitar() {
        println("Esta receta [${this.id}] ha sido habilitada")
    }
}
