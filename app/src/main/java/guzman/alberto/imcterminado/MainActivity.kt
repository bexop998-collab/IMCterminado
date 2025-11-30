package guzman.alberto.imcterminado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import guzman.alberto.imcterminado.ui.componentes.Cardparaaltura
import guzman.alberto.imcterminado.ui.componentes.Cardparapeso
import guzman.alberto.imcterminado.ui.theme.IMCterminadoTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IMCterminadoTheme {
                IMC()
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun IMCcomposable(modifier: Modifier = Modifier){
    Column (modifier = modifier.fillMaxSize())
    {
        Row (Modifier.fillMaxSize().weight(1f),
            Arrangement.SpaceEvenly){
            Cardparapeso(incPeso = {}, decPeso = {})
            Cardparaaltura(incAltura = {}, decAltura = {})
        }
        Box(Modifier.fillMaxSize().weight(1f),contentAlignment = Alignment.Center){
            Text(text = "Calcular", fontSize = 40.sp)
        }
        Box(Modifier.fillMaxSize().weight(1f),contentAlignment = Alignment.Center){
            Text(text = "Limpiar", fontSize = 40.sp)
        }
    }
}

@Composable
fun IMC(modifier: Modifier = Modifier) {

    var peso by remember { mutableStateOf(80) }
    var altura by remember { mutableStateOf(170) }
    var imc by remember { mutableStateOf(0.0) }

    val incP: () -> Unit = { peso++ }
    val decP: () -> Unit = { if (peso > 1) peso-- }
    val incA: () -> Unit = { altura++ }
    val decA: () -> Unit = { if (altura > 1) altura-- }

    Column(modifier = modifier.fillMaxSize()) {

        Row(
            Modifier.fillMaxSize().weight(1f),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Cardparapeso(
                peso = peso,
                incPeso = incP,
                decPeso = decP
            )
            Cardparaaltura(
                altura = altura,
                incAltura = incA,
                decAltura = decA
            )
        }
        Box(
            Modifier.fillMaxSize().weight(1f),
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.material3.Button(onClick = {
                val alturaM = altura / 100.0
                imc = peso / (alturaM * alturaM)
            }) {
                Text("Calcular", fontSize = 30.sp)
            }
        }
        Box(
            Modifier.fillMaxSize().weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "IMC: ${"%.2f".format(imc)}",
                fontSize = 40.sp
            )
        }

        Box(
            Modifier.fillMaxSize().weight(1f),
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.material3.Button(onClick = {
                peso = 80
                altura = 170
                imc = 0.0
            }) {
                Text("Limpiar", fontSize = 30.sp)
            }
        }
    }
}