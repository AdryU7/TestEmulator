package com.adryuseven.testemulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import coil.compose.AsyncImage
import com.adryuseven.testemulator.ui.theme.TestEmulatorTheme
import java.util.UUID

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestEmulatorTheme {
                //Components()
                //MyLazyRowText()
                //MyLazyRowImages()
                //MyLazyRowImageWeb()
                //MyLazyVerticalGrid()
                //MyLazyHorizontalGrid()
                //MyCard()
                //MyElevatedCard()
                //MyOutlinedCard()

                // ==== STATE MANAGEMENT ====
                //RememberExample()
                //RememberSaveableExample()
                //MyScreen()
                //MyScreen2()
                //CounterScreen()
                //MyDerivedState()
                //MyMutableStateListOf()
                //MyMutableStateListOfSaver()
                //UserListScreen()

                // ==== RECOMPOSICION ====
                //RecompositionExample()
                //CounterCicloDeVida()
                ListaDeTareasScreen()
            }
        }
    }
}
// ==== CICLO DE VIDA Y RECOMPOSICION ====

// == Recomposicion ==
@Composable
fun RecompositionExample() {
    var isClicked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (isClicked) "Botón Presionado" else "Presione el botón",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {isClicked =! isClicked},
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isClicked) Color.Red else Color.Blue
            )
        ) {
            Text(text = if (isClicked) "Revertir" else "Presionar")
        }
    }
}
// == Ciclo de vida ==
@Composable
fun CounterCicloDeVida() {
    var count by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        println("Compose inicializado por primera vez")
    }
    println("La pantalla se está recomponiendo")

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Contador: $count",
            fontSize = 24.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { count++ }
        ) {
            Text(text = "Incrementar")
        }
    }
}
// == Claves en recomposicion ==

// Crear un modelo para tareas
data class Tarea (val id: String, val descripcion: String)
// Funcion de la lista inicial
fun listaInicialDeTareas(): List<Tarea> {
    // Generar de forma predeterminada
    return listOf( // -> lista almacenada
        Tarea(id = UUID.randomUUID().toString(), descripcion = "Trabajar en Consigue Ventas :)"),
        Tarea(id = UUID.randomUUID().toString(), descripcion = "Terminar Fajas Sophia"),
        Tarea(id = UUID.randomUUID().toString(), descripcion = "Diseñar GiBravo"),
    )
}
// Visualizar el funcionamiento de las claves en recomposicion con Composable
@Composable
fun ListaDeTareasScreen() {
    // Envolver lista inmutable a un estado mutable
    var tareas by remember { mutableStateOf(listaInicialDeTareas()) }
    // UI
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Button(
            onClick = { // Agregar nueva tarea
                tareas = tareas + Tarea(
                    id = UUID.randomUUID().toString(),
                    descripcion = "Nueva Tarea"
                )
            },
            modifier = Modifier.fillMaxWidth() // Para que el boton se visualice
        ) {
            Text(text = "Agregar Tarea")
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // items es la encargada de recorrer todas las tareas con su propio id
            items(tareas, key = {it.id}){ tarea ->
                TareaItem(
                    tarea = tarea, // cada elemento de la lista
                    onDelete = { tareaDelete -> // callback para eliminar
                        tareas = tareas.filter { it.id != tareaDelete.id }
                    }
                )
            }
        }
    }
}
@Composable
fun TareaItem(tarea: Tarea, onDelete: (Tarea) -> Unit) {
    Card(
        modifier = Modifier.fillMaxSize().padding(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = tarea.descripcion,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            IconButton(
                onClick = {onDelete(tarea)}
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar tarea"
                )
            }
        }
    }
}
// ==== XXXXX ====

// ==== STATE MANAGEMENT ====
@Composable
fun RememberExample() {
    // remember: mantener el estado entre Recomposiciones
    var count by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Contador: $count",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { count++ }
        ) {
            Text(text = "Incrementar")
        }
    }
    /*
    * cuándo utilizar Remember?
    *
    * Podemos utilizarlo cuando queremos que un valor se mantenga dentro de una recomposición.
    * También para estados locales dentro de un composable.
    * Y si no, requerimos compartir el estado entre pantallas
    * */
}

@Composable
fun RememberSaveableExample() {
    /* rememberSaveable: permitir que el Estado persista a las recomposiciones, también a las
    rotaciones de pantalla y también a los cambios de ciclo de vida que tenga esta actividad.*/
    var myName by rememberSaveable { mutableStateOf("") } // -> Estado de tipo string

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Ingrese su nombre y luego gire su pantalla",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = myName,
            onValueChange = {myName = it},
            label = {Text(text = "Ingresa tu nombre")},
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {myName = ""}
        ) {
            Text(text = "Borrar nombre")
        }
    }
}

// == State Hoisting - Elevación de estado ==
@Composable
fun MyScreen() { // Componente PADRE
    var text by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Componente HIJO
        MyOutlinedTextField(text = text, onTextChange = {text = it})
    }
}
@Composable
fun MyOutlinedTextField(text : String, onTextChange : (String) -> Unit){
    OutlinedTextField(
        value = text,
        onValueChange = onTextChange,
        label = {Text(text = "Escribe algo")},
        modifier = Modifier.fillMaxWidth()
    )
}
@Composable
fun MyScreen2() {
    var isChecked by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Modo oscuro: ${if (isChecked) "Activado" else "Desactivado"}")
        Spacer(modifier = Modifier.height(8.dp))
        MySwitch(
            checked = isChecked, // Estado true / false
            onCheckedChanged = {isChecked = it} // Funcion para actualizar el estado
        )
    }
    /*
    Como podemos visualizar como el estado está inicializado en false, pues el texto nos muestra desactivado,
    ya que el valor de ese cheque antes de pasárselo al hijo es false.
    Ahora el flujo es el mismo.
    El padre le pasa al hijo como argumento, el estado actual que es falso y la función que nos permitirá
    actualizar ese estado por si requerimos cambiarlo a true, entonces vamos a presionarlo.

    De esa manera el switch recibe un nuevo estado y en base a ello realiza una nueva recomposición.
    * */
}
@Composable
fun MySwitch(checked: Boolean, onCheckedChanged: (Boolean) -> Unit) {
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChanged,
        colors = SwitchDefaults.colors(
            checkedThumbColor = MaterialTheme.colorScheme.primary, // Activado
            uncheckedThumbColor = MaterialTheme.colorScheme.onSurface, // Desactivado
        )
    )
}

// == Derived State ==
@Composable
fun CounterScreen() {
    var count by remember { mutableIntStateOf(0) }
    // derivando un estado de otros estados sin ser mutable directamente
    val esPar by remember { derivedStateOf { count % 2 == 0 } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Contador: $count")
        Text(text = if (esPar) "Es par" else "Es impar")
        Button(
            onClick = {count++}
        ) {
            Text(text = "Incrementer")
        }
    }
}

@Composable
fun MyDerivedState() {
    var text by rememberSaveable { mutableStateOf("") }

    val textColor by remember {
        // Solo se ejecuta si el estado base cambia
        derivedStateOf {
            if (text.length > 10) Color.Red else Color.Blue
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = {text = it},
            label = {Text(text="Escribe algo")}
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Longitud: ${text.length}",
            color = textColor,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

// == Mutable State List ==
@Composable
fun MyMutableStateListOf() {
    // remember: mantener estados entre recomposiciones
    val itemsList = remember { mutableStateListOf("Item 1","Item 2","Item 3") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button (
            onClick = {itemsList.add("Item ${itemsList.size + 1}")}
        ) {
            Text(text = "Agregar item")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(itemsList) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(item, style = MaterialTheme.typography.bodyLarge)

                        IconButton(
                            onClick = {itemsList.remove(item)}
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar")
                        }
                    }
                }
            }
        }
    }
}
// == ¡¡ Saver !! ==
// SnapshotStateList: Tipo de dato complejo que queremos guardar y restaurar
val listSaver = listSaver<SnapshotStateList<String>, String>(
    save = {it.toList()},
    restore = {it.toMutableStateList()}
)

@Composable
fun MyMutableStateListOfSaver() {
    val itemsList = rememberSaveable(saver = listSaver) {
        mutableStateListOf("Item 1","Item 2","Item 3")
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button (
            onClick = {itemsList.add("Item ${itemsList.size + 1}")}
        ) {
            Text(text = "Agregar item")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(itemsList) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(item, style = MaterialTheme.typography.bodyLarge)

                        IconButton(
                            onClick = {itemsList.remove(item)}
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar")
                        }
                    }
                }
            }
        }
    }
}
// == Mutable State Map ==
@Composable
fun UserListScreen() {
    val users = remember {
        mutableStateMapOf(
            1 to "Manuel",
            2 to "Alvaro",
            3 to "Mia"
        )
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Button(
            onClick = {
                // Encontrar el ID maximo al actual
                val newId = (users.keys.maxOrNull() ?: 0)+1
                users[newId] = "Usuario $newId"
            }
        ) {
            Text(text = "Agregar usuario")
        }

        Spacer(modifier = Modifier.height(16.dp))
        // Convertir el mapa en una lista para poder realizar el recorrido
        LazyColumn {
            items(users.toList()) { (id, name) ->
                UserItem(id = id, name = name, onDelete = {users.remove(id)})
            }
        }
    }
}
// Función para poder recibir como parámetros lo que envió el componente anterior.
@Composable
fun UserItem(id: Int, name: String, onDelete: ()->Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column{
                Text(text = "ID: $id", style = MaterialTheme.typography.bodyLarge)
                Text(text = name, style = MaterialTheme.typography.bodyMedium)
            }
            IconButton(
                onClick = onDelete
            ) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar")
            }
        }
    }
}
// ==== XXXXX ====

// ==== CARDS ====
// == CARD ==
@Composable
fun MyCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(15.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.image_card),
                contentDescription = "Imagen del card",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Titulo del Card",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Descripcion breve del contenido, escribe lo que quieras y si te gusta suscribete",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(
                onClick = {},
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(text = "Presione aqui")
            }
        }
    }
}
// == ELEVATED CARD ==
@Composable
fun MyElevatedCard() {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 15.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Titulo de la tarjeta",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Este es un ejemplo de ElevatedCard en Jetpack Compose",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
// == OUTLINED CARD ==
@Composable
fun MyOutlinedCard() {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Titulo de la tarjeta",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Esta tarjeta tiene un borde que se usa para resaltar informacion sin sobrecargar la UI.",
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = {},
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(text = "Presione aqui")
            }
        }
    }
}
// ==== XXXXX ====

// ==== LISTS ====
// == LAZY COLUMN ==
@Composable
fun MyLazyColumn() {
    val itemsList = List(100) {"Elemento Nº $it"}

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text(
                text = "Encabezado de la lista",
                color = MaterialTheme.colorScheme.primary,
                fontSize = 20.sp
            )
        }

        items(itemsList) { element ->
            Text(text = element, fontSize = 20.sp)
        }

        item {
            Text(
                text = "Pie de la lista",
                color = MaterialTheme.colorScheme.primary,
                fontSize = 20.sp
            )
        }
    }
}
// == LAZY ROW ==
@Composable
fun MyLazyRowText() {
    val itemsLanguages = listOf("Kotlin","JavaScript","Python","Java","Dart","PHP")

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(itemsLanguages) { language ->
            Text(
                text = language,
                modifier = Modifier
                    .padding(10.dp)
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(16.dp),
                color = Color.White,
                fontSize = 20.sp,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun MyLazyRowImages() {
    val listImages = listOf(
        R.drawable.perro,
        R.drawable.zorro,
        R.drawable.erizo,
        R.drawable.loro,
        R.drawable.conejo,
        R.drawable.oso
    )

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(listImages){image ->
            Image(
                painter = painterResource(id = image),
                contentDescription = "Imagen del animal",
                modifier = Modifier
                    .size(180.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
fun MyLazyRowImageWeb() {
    val imageUrls = listOf(
        "https://cdn.pixabay.com/photo/2012/04/26/21/56/arequipa-43281_1280.jpg",
        "https://cdn.pixabay.com/photo/2021/11/10/14/27/lima-6784100_1280.jpg",
        "https://cdn.pixabay.com/photo/2015/02/13/21/36/peru-635857_1280.jpg",
        "https://cdn.pixabay.com/photo/2018/12/12/06/51/trujillo-3870245_1280.jpg",
        "https://cdn.pixabay.com/photo/2012/04/26/21/56/arequipa-43282_1280.jpg"
    )

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(imageUrls){imageUrl ->
            AsyncImage(
                model = imageUrl,
                contentDescription = "Imagen de la url",
                modifier = Modifier
                    .size(180.dp)
                    .clip(RoundedCornerShape(15.dp)),
                contentScale = ContentScale.Crop
            )
        }
    }
}
// == LAZY VERTICAL GRID ==
@Composable
fun MyLazyVerticalGrid() {
    val myElements = List(20) {
        "Elemento ${it+1}"
    }

    LazyVerticalGrid(
        //columns = GridCells.Adaptive(120.dp), /*Ancho minimo de la celda*/
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize()
    ) {
        items(myElements){ myElement ->
            GridItem(element = myElement)
        }
    }
}
@Composable
fun GridItem(element: String) {
    Box(
        modifier = Modifier
            .padding(8.dp)
            .background(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(12.dp)
            )
            .fillMaxWidth()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Iconos de la celda",
                modifier = Modifier.size(60.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = element, fontWeight = FontWeight.Bold)
        }
    }
}
// == LAZY HORIZONTAL GRID ==
@Composable
fun MyLazyHorizontalGrid() {
    val myElements = List(20) {
        "Elemento ${it+1}"
    }

    LazyHorizontalGrid(
        //rows = GridCells.Fixed(4),
        rows = GridCells.Adaptive(100.dp), /*La celda debe tener minimo 100.dp de alto*/
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(myElements){ myElement ->
            GridItemHorizontal(element = myElement)
        }
    }
}
@Composable
fun GridItemHorizontal(element: String) {
    Box(
        modifier = Modifier
            .width(120.dp)
            .height(100.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .border(
                2.dp,
                MaterialTheme.colorScheme.primary,
                RoundedCornerShape(16.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = element,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}
// ==== XXXXX ====

@Composable
fun Components() {
    MyConstraintLayout() // Layout
}

// ==== LAYOUTS ====
@Composable
fun MyColumn() {
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        MyOutlinedButton()
        MyTextButton()
        MyImage()
        MyIcon()
    }
}

@Composable
fun MyRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(15.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "Elemento 1")
        Text(text = "Elemento 2")
    }
}

@Composable
fun MyBox() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.imagen_fondo),
            contentDescription = "Imagen de fondo",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Text(
            text = "Curso de Jetpack Compose",
            style = TextStyle(
                color = Color.Black,
                fontSize = 25.sp
            )
        )

        Button(
            onClick = {},
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(text = "Presione")
        }
    }
}

@Composable
fun MyConstraintLayout() {
    ConstraintLayout(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        // Referencias para utilizar las restricciones
        val (image, name, description, button) = createRefs()

        Image (
            painter = painterResource(id = R.drawable.perfil),
            contentDescription = "Imagen de perfil",
            modifier = Modifier
                .size(100.dp)
                // Aplicar restricciones con el elemento parent para posicionar la imagen
                .constrainAs(image){
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                },
            contentScale = ContentScale.Crop
        )

        Text(
            text = "Cristiano Ronaldo",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                // Aplicar restricciones con el elemento image para posicionar el nombre
                .constrainAs(name){
                    top.linkTo(image.top)
                    start.linkTo(image.end, margin = 16.dp) // Dar margen para dar distancia al contenido
                }
        )

        Text(
            text = "Jugador de Portugal",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .constrainAs(description){
                    // Posicionar la descripcion con el elemento name y un margen
                    top.linkTo(name.bottom, margin = 4.dp)
                    start.linkTo(name.start)
                    // Alinear con el borde derecho del contenedor
                    end.linkTo(parent.end)
                    // Ocupar t0do el ancho de la parte izquierda y derecha del texto
                    width = Dimension.fillToConstraints
                }
        )

        Button(
            onClick = {},
            modifier = Modifier
                .constrainAs(button){
                    top.linkTo(description.bottom, margin = 16.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
        ) {
            Text(text = "Seguir")
        }
    }
}
// ==== XXXXX ====

/* == Previous Components ==
    Button(
        onClick = {

        },
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ),
        shape = RoundedCornerShape(15.dp)
    ) {
        Icon(Icons.Default.Person, contentDescription = "Icono persona")
        Text(text = "Presionar")
    }

    Spacer(modifier = Modifier.height(30.dp))
    MyOutlinedButton()
    Spacer(modifier = Modifier.height(30.dp))
    MyTextButton()
    Spacer(modifier = Modifier.height(30.dp))
    MyImage()
    Spacer(modifier = Modifier.height(30.dp))
    MyIcon()

   == Horizontal Divider ==
    Text(text = "Seccion 1",
            style = MaterialTheme.typography.bodyLarge)

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 15.dp),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.primary
        )

        Text(text = "Seccion 2",
            style = MaterialTheme.typography.bodyLarge)

   == Circular and Linear Progress Indicator ==
        CircularProgressIndicator(
            modifier = Modifier.size(60.dp),
            strokeWidth = 6.dp,
            color = MaterialTheme.colorScheme.primary,
        )

        Spacer(modifier = Modifier.height(30.dp))

        LinearProgressIndicator(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary
        )
   == CANVAS ==
   Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val backgroundColor = MaterialTheme.colorScheme.primary

        Canvas(
            modifier = Modifier
                .size(300.dp)
                .padding(15.dp)
        ) {
            drawCircle(
                color = backgroundColor,
                radius = size.minDimension/4 // radius = 75
            )
        }
    }
*/

@Composable
fun MyOutlinedButton() {
    OutlinedButton(
        onClick = {},
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.primary
        ),
        shape = RoundedCornerShape(15.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
        modifier = Modifier
            .shadow(4.dp, shape = RoundedCornerShape(15.dp))
    ) {
        Icon(Icons.Default.Favorite,
            contentDescription = "Icono de favoritos",
            modifier = Modifier.size(25.dp))
        Text(text = "Favoritos")
    }
}

@Composable
fun MyTextButton() {
    TextButton(
        onClick = {},
        colors = ButtonDefaults.textButtonColors(
            contentColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Text(text = "Presione aquí")
    }
}

@Composable
fun MyText() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Texto con modificadores",
            fontSize = 25.sp,
            modifier = Modifier // los eventos y elementos se aplican de forma secuencial
                .clickable {

                }
                .background(Color.Green)
                .border(2.dp, Color.Black)
                .padding(16.dp)
        )
    }
}
/*
@Composable
fun Greetings(name: String) {
    Text(text = "Hi, $name!")
}

@Preview(
    name = "Vista previa funcion",
    showBackground = true,
    widthDp = 200,
    heightDp = 100
)
@Composable
fun GreetingsPreview(){
    Greetings(name = "Jorge")
}*/

@Composable
fun MyImage() {
    Image(
        painter = painterResource(id = R.drawable.mi_imagen),
        contentDescription = "Descripcion de la imagen",
        modifier = Modifier
            .size(150.dp)
            .clip(CircleShape)
            .border(2.dp, Color.Yellow, CircleShape),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun MyIcon() {
    Icon(
        imageVector = Icons.Default.Home,
        contentDescription = "Descripcion del icono",
        modifier = Modifier.size(35.dp),
        tint = MaterialTheme.colorScheme.primary
    )
}