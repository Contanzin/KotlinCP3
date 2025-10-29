package br.com.rm99867.cp_b.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import br.com.rm99867.cp_b.model.Cinemas

@Composable
fun CinemaItem (
    cinemas: Cinemas,
    onClick: ((Cinemas) -> Unit)? = null
) {
    Column( verticalArrangement =
        Arrangement.Center,
        horizontalAlignment =
            Alignment.CenterHorizontally) {
        Card(
            shape = CircleShape,
            modifier = Modifier.size(100.dp)
                .clickable(enabled = onClick != null) {
                    onClick?.invoke(cinemas)
                },
            elevation =
                CardDefaults.cardElevation(
                    defaultElevation =
                        4.dp
                )
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement =
                    Arrangement.Center,
                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = cinemas.foto),
                    contentDescription = cinemas.nome,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(80.dp)
                        .padding(8.dp)
                )
            }
        }
        Text(cinemas.nome)
    }
}