package br.com.rm99867.cp_b

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.rm99867.cp_b.repository.getAllCinemas
import br.com.rm99867.cp_b.repository.getAllFilmes
import br.com.rm99867.cp_b.repository.getFilmesBy
import br.com.rm99867.cp_b.ui.components.CinemaItem
import br.com.rm99867.cp_b.ui.components.FilmeItem
import br.com.rm99867.cp_b.ui.theme.CPBTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CPBTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   FilmesScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun FilmesScreen(modifier: Modifier){
    var FilmesState by remember { mutableStateOf(getAllFilmes()) }
    var CinemasState by remember { mutableStateOf(getAllCinemas()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ){
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(CinemasState) { cinemas ->
                CinemaItem(cinemas) {
                   // CinemasState = getFilmesBy(cinemas)
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        ) {
            items(FilmesState) { filme ->
                FilmeItem(filme)
            }
        }


    }
}



@Preview(showBackground = true)
@Composable
fun GameScreenPreview(modifier: Modifier = Modifier) {
    CPBTheme {
       FilmesScreen(modifier = Modifier)
    }
}