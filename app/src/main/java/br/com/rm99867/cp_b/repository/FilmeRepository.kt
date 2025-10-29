package br.com.rm99867.cp_b.repository

import br.com.rm99867.cp_b.R
import br.com.rm99867.cp_b.model.Filmes

val TheShining = Filmes("The Shining", "Um filme de terror daora", 12.99, capa = R.drawable.fotolegal )
val OsCarrinhos = Filmes("Os Carrinhos", "Versao pior de carros", 0.99, capa = R.drawable.fotolegal )
val StarWars = Filmes("Star Wars Capitulo V", "AKA o melhor filme da franquia", 4.05, capa = R.drawable.fotolegal )
val CallOfDuty = Filmes("Call of Duty", "Pq estao fazendo filme disso?", 9.35, capa = R.drawable.fotolegal )

fun getAllFilmes():
        List<Filmes>{
    return listOf(
        TheShining,
        OsCarrinhos,
        StarWars,
        CallOfDuty
    )
}