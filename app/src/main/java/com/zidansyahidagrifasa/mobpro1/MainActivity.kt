package com.zidansyahidagrifasa.mobpro1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zidansyahidagrifasa.mobpro1.model.Hewan
import com.zidansyahidagrifasa.mobpro1.ui.theme.Mobpro1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Mobpro1Theme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {

    val daftarHewan = listOf(
        Hewan("Ayam", R.drawable.ayam),
        Hewan("bebek", R.drawable.bebek),
        Hewan("Domba", R.drawable.domba),
        Hewan("Kambing", R.drawable.kambing),
        Hewan("Sapi", R.drawable.sapi)
    )

    var index by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(id = R.string.app_name))
                }
            )
        }
    ) { innerPadding ->

        ScreenContent(
            hewan = daftarHewan[index],
            modifier = Modifier.padding(innerPadding),
            onClick = {
                index = if (index == daftarHewan.size - 1) 0 else index + 1
            }
        )
    }
}

@Composable
fun ScreenContent(
    hewan: Hewan,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = hewan.imageResId),
            contentDescription = stringResource(
                id = R.string.gambar,
                hewan.nama
            ),
            modifier = Modifier.size(250.dp),
            contentScale = ContentScale.Fit
        )

        Text(
            text = hewan.nama,
            fontSize = 30.sp,
            modifier = Modifier.padding(top = 16.dp)
        )

        Button(
            onClick = onClick,
            modifier = Modifier.padding(top = 16.dp),
            contentPadding = PaddingValues(16.dp)
        ) {

            Text(text = stringResource(id = R.string.lanjut))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    Mobpro1Theme {
        MainScreen()
    }
}