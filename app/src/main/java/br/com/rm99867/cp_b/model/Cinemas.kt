package br.com.rm99867.cp_b.model

data class Cinemas(
    val nome: String,
    val foto: Int,
    val CatalogoDeFilme: List<Filmes>
)

