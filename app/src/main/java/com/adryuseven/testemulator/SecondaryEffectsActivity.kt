package com.adryuseven.testemulator

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adryuseven.testemulator.ui.theme.TestEmulatorTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class SecondaryEffectsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestEmulatorTheme {
                //DatosUsuarioScreen()
                //MySecondScreen()
                //CounterLaunchedEffect()
                //RememberCoroutineScopeExample()
                //CoroutineScopeExample()
                //SideEffectExample()
                //CoroutineSuspendExample()
                //DisposableEffectExample()
                //RememberUpdatedStateExample()
                //ProduceStateExample()
                //RandomPhrases()
                SnapshotFlowExample()
            }
        }
    }
}

// ==== Manejo de Efectos Secundarios ====

// == Ejemplo con conceptos: ==

// Funcion suspendida
suspend fun obtenerDatosAPI(): String {
    // delay suspende la ejecución de nuestra función sin bloquear el hilo
    // principal, permitiendo que otras tareas sigan ejecutándose en paralelo.
    delay(2000.milliseconds)
    return "Mario Castañeda"
}

@Composable
fun DatosUsuarioScreen() {
    var usuario by remember { mutableStateOf<String?>(null) }

    var isLoading by remember { mutableStateOf(true) }
    // Especificando que se va a ejecutar cuando se componga la función Composable
    LaunchedEffect(Unit) {
        usuario = obtenerDatosAPI() // Una corrutina nos permite realizar tareas asíncronas, como por ejemplo la carga de datos.
        isLoading = false
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isLoading) {
            CircularProgressIndicator()
        } else {
            usuario?.let {
                Text(
                    text = "Bienvenido(a): $it",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    }
}

// == LaunchedEffect ==

//Ejemplo basico
@Composable
fun MySecondScreen() {
    // Argunmento Unit para que LaunchedEffect se ejecute una sola vez cuando se
    // componga el Composable
    LaunchedEffect(Unit) {
        //CoroutineScope
        delay(2000.milliseconds) // Llamado de funciones suspendidas
        Log.d("LaunchedEffect", "Se ejecuto despues de 2 segundos")
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Hello Everyone")
    }
}

//Ejemplo con clave de estado
@Composable
fun CounterLaunchedEffect() { // Es útil cuando queremos que un efecto secundario se ejecute nuevamente en respuesta a cambios en el estado.
    var counter by remember { mutableIntStateOf(0) }
    LaunchedEffect(counter) {
        // cada vez que Counter cambie la corrutina anterior se va a cancelar y se ejecuta una nueva con el nuevo valor.
        Log.d("LaunchedEffect", "El contador cambio a: $counter")
    }
    // UI
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Contador: $counter",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {counter++} // Incrementar el valor
        ) {
            Text(text = "Incrementar")
        }
    }
}

// == rememberCoroutineScope ==

@Composable
fun RememberCoroutineScopeExample() {
    val coroutineScope = rememberCoroutineScope()

    var text by remember { mutableStateOf("Presiona el botón") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { // Realiza tareas de forma asincrona (los coroutines son tareas que se ejecutan sin bloquear el hilo principal)
                coroutineScope.launch {
                    text = "Cargando"
                    delay(2000.milliseconds)
                    text = "Tarea completada"
                }
            }
        ) {
            Text(text = "Ejecutar tarea")
        }
    }
}

// == Funciones suspendidas y corrutinas ==

// Funcion suspendida para simular una tarea que se ejecuta de manera lenta
suspend fun slowTask(){
    Log.d("Corrutinas", "Iniciando tarea lenta")
    delay(3000.milliseconds)
    Log.d("Corrutinas", "Tarea lenta finalizada")
}
// Ejecutar la funcion suspendida dentro de un CoroutineScope
@Composable
fun CoroutineScopeExample() {
    val coroutineScope = rememberCoroutineScope()
    // UI
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = { // Ejecutar la corrutina manualmente
                coroutineScope.launch {
                    // Ambito donde ejecutar funciones suspendidas
                    slowTask()
                }
            }
        ) {
            Text(text = "Iniciar tarea lenta")
        }
    }
}

// == SideEffect ==

// Una lista que solo recomponga una vez
@Composable
fun SideEffectExample() {
    var items by rememberSaveable { mutableStateOf(listOf("Item 1","Item 2","Item 3")) }

    SideEffect { // Envia registros a estados externos al sistema de composicion
        Log.d("SideEffectExample","La lista tiene ${items.size} elementos")
    }
    // UI
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text(
            text = "Lista de elementos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(items) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Text(
                        text = item,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}

// == Diferencia entre Función suspendida y Corrutina suspendida ==

// Coroutine Suspend - Tarea lenta
suspend fun tareaLenta(){
    Log.d("Corrutina", "Iniciando tarea lenta")
    delay(3000.milliseconds)
    Log.d("Corrutina", "Tarea lenta finalizada")
}
// Ejecutar la funcion suspendida dentro de un CoroutineScope
@Composable
fun CoroutineSuspendExample() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LaunchedEffect(Unit) {
            tareaLenta()
        }
        Text(text = "Revisemos el logcat para ver el flujo de la tarea")
    }
}

// == DisposableEffect ==

// Ejemplo de implementacion
@Composable
fun DisposableEffectExample() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DisposableEffect(Unit) {
            Log.d("DisposableEffect","El composable se ha compuesto")

            onDispose { // Se ejecuta cuando el Composable se elimina de la composicion y evita fugas de memoria, ej: pasar pantalla o cerrar app
                Log.d("DisposableEffect","El composable ha salido de la composicion")
            }
        }
        Text(
            text = "Este es un ejemplo con DisposableEffect",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )
    }
}

// == rememberUpdatedState ==

// Ejemplo de implementacion: Obtener el ultimo valor que contenga un estado y poder mandar esa informacion a un efecto secundario
@Composable
fun RememberUpdatedStateExample() {
    var message by remember { mutableStateOf("Hola desde Compose") }

    val context = LocalContext.current
    // Este estado siempre se mantendra actualizado sin reiniciar efectos secundarios
    val currentMessage by rememberUpdatedState(newValue = message)
    // UI
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {
                message = "Mensaje actualizado"
            },
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "Mostrar mensaje actualizado")
        }
        // Efecto secundario
        LaunchedEffect(Unit) {
            delay(5000.milliseconds)
            // Mostrar mensaje emergente en pantalla
            Toast.makeText(context, currentMessage, Toast.LENGTH_SHORT).show()
        }
    }
}

// == produceState ==

// Ejemplo de implementacion: Producir y gestionar un estado dentro de una corrutina
@Composable
fun ProduceStateExample() {
    // Valor declarado es un produceState con un estado inicial
    val datos: State<String> = produceState(initialValue = "Cargando...") {
        delay(3000.milliseconds)
        // Valor a sustituir
        value = "Datos cargados correctamente"
    }
    // UI
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Visualizar estado actual
        Text(text = datos.value)
    }
}
// Ejemplo 2
@Composable
fun RandomPhrases() {
    val phrase by produceState<String?>(initialValue = null) {
        delay(2000.milliseconds)
        // Retornar una lista
        value = listOf(
            "Certus: Tu entrada al mundo laboral.",
            "Toulouse: Vive de lo que amas.",
            "Metro: Precios más bajos, siempre.",
            "UCV: Solo para los que quieren salir adelante."
        ).random()
    }
    // UI
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (phrase == null){
            CircularProgressIndicator()
        }else{
            Text(
                text = phrase!!, // En caso de que la frase ya no sea nula
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center,
                fontSize = 20.sp,
                modifier = Modifier.padding(16.dp)
            )
        } // Una vez que el estado se haya actualizado, el composable Text se va a recomponer automaticamente
    }
}

@Composable
fun SnapshotFlowExample() {
    val textState = remember { mutableStateOf("") }
    val showAlert = remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        snapshotFlow { textState.value } // valor actual
        // recoger el nuevo valor emitido por el Snapshot
            .collect { text -> // obtener el valor mas reciente de textState
                // Asignando valor a showAlert
                showAlert.value = text.contains("Alfonso", ignoreCase = true)
            }
    }
    // UI
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = textState.value, // texto actual
            onValueChange = { textState.value = it },
            label = { Text(text = "Escribe algo...") },
            modifier = Modifier.fillMaxWidth()
        )

        if (showAlert.value) {
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = "Has escrito Alfonso",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}