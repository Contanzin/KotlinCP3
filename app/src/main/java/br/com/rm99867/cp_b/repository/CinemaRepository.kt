package br.com.rm99867.cp_b.repository

import br.com.rm99867.cp_b.R
import br.com.rm99867.cp_b.model.Cinemas
import br.com.rm99867.cp_b.model.Filmes


    val Cinemark = Cinemas("Cinemark", R.drawable.fotolegal, CatalogoDeFilme = listOf(TheShining, StarWars, OsCarrinhos, CallOfDuty))
    val Cineapolis = Cinemas("Cineapolis", R.drawable.fotolegal, CatalogoDeFilme = listOf(TheShining, OsCarrinhos, CallOfDuty))
    val CinemaTop = Cinemas("Cinetop", R.drawable.fotolegal, CatalogoDeFilme = listOf( OsCarrinhos, CallOfDuty))

    fun getAllCinemas():List<Cinemas>
    {
        return listOf(
            Cinemark,
            Cineapolis,
            CinemaTop
        )

    }
fun getFilmesBy(cinema: String
): List<Cinemas> {
    return getAllCinemas().filter {

        it.nome.contains(cinema)

    }
}

//fun getBoardGamesBy(title: String):
//        List<BoardGame> {
//    return getAllBoardGames().filter {
//        it.title.startsWith(prefix =
//            title, ignoreCase = true)
//    }
//}