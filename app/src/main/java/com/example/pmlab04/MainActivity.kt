package com.example.pmlab04

import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pmlab04.ui.theme.PMLab04Theme
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PMLab04Theme {
                AllComponentsView()
            }
        }
    }
}

@Composable
fun LazyColumnContainer() {
    Text("Uso del LazyColumnContainer", style = MaterialTheme.typography.labelLarge)
    LazyColumn(modifier = Modifier.height(150.dp)) {
        items(5) { index ->
            Text(text = "Item $index", modifier = Modifier.padding(4.dp))
        }
    }
}

@Composable
fun LazyRowContainer() {
    Text("Uso del LazyRowContainer", style = MaterialTheme.typography.labelLarge)
    LazyRow(modifier = Modifier.height(50.dp)) {
        items(5) { index ->
            Text("Item $index", modifier = Modifier.padding(8.dp))
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun GridContainer() {
    Text("Uso del GridContainer", style = MaterialTheme.typography.labelLarge)
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .height(120.dp)
            .fillMaxWidth()
    ) {
        items(6) { index ->
            Text("Item $index", modifier = Modifier.padding(8.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldContainer() {
    Text("Uso del Scaffold", style = MaterialTheme.typography.labelLarge)
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("TopAppBar") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .padding(8.dp)) {
            Text("Contenido dentro del Scaffold.")
        }
    }
}

@Composable
fun SurfaceContainer() {
    Text("Uso del SurfaceContainer", style = MaterialTheme.typography.labelLarge)
    Surface(
        color = Color(0xFFE0E0E0),
        shadowElevation = 4.dp,
        modifier = Modifier.padding(8.dp)
    ) {
        Text("Texto dentro de Surface", modifier = Modifier.padding(8.dp))
    }
}

@Composable
fun ChipContainer() {
    Text("Uso del ChipContainer", style = MaterialTheme.typography.labelLarge)
    AssistChip(
        onClick = {},
        label = { Text("Etiqueta") },
        leadingIcon = {
            Icon(Icons.Default.Star, contentDescription = null)
        }
    )
}

@Composable
fun CheckboxControl() {
    Text("Uso del Checkbox", style = MaterialTheme.typography.labelLarge)
    var checked by remember { mutableStateOf(false) }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Text(if (checked) "Marcado" else "No marcado")
    }
}

@Composable
fun FloatingActionButtonControl() {
    Text("Uso del FloatingActionButton", style = MaterialTheme.typography.labelLarge)
    FloatingActionButton(onClick = {}) {
        Icon(Icons.Default.Add, contentDescription = "Agregar")
    }
}

@Composable
fun OutlinedTextFieldControl() {
    Text("Uso del OutlinedTextFieldControl", style = MaterialTheme.typography.labelLarge)
    var text by remember { mutableStateOf("") }

    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Nombre") },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun CardControl() {
    Text("Uso del Card", style = MaterialTheme.typography.labelLarge)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Título de la tarjeta", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Mensaje de la Tarjeta")
        }
    }
}

@Composable
fun ImageControl() {
    Text("Uso del Image", style = MaterialTheme.typography.labelLarge)
    Image(
        painter = painterResource(id = R.drawable.tecsup_image),
        contentDescription = "Una imagen de ejemplo",
        modifier = Modifier
            .size(80.dp)
            .padding(8.dp)
    )
}

@Composable
fun AlertDialogControlFull() {
    var open by remember { mutableStateOf(false) }

    Text("Uso del AlertDialog", style = MaterialTheme.typography.labelLarge)
    Button(
        onClick = { open = true },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Blue,
            contentColor = Color.White
        )
        ) {
        Text("Mostrar diálogo")
    }

    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            title = { Text("Título") },
            text = { Text("Alerta") },
            confirmButton = {
                TextButton(onClick = { open = false }) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { open = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
fun SnackbarControl() {
    val snackbarHostState = remember { SnackbarHostState() }
    var show by remember { mutableStateOf(false) }

    Text("Uso del Snackbar", style = MaterialTheme.typography.labelLarge)
    Button(
        onClick = { show = true },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Yellow,
            contentColor = Color.Black
        )
        ) {
        Text("Mostrar snackbar")
    }

    /* Muestra el host */
    SnackbarHost(hostState = snackbarHostState)

    /* Si es True,  muestra el mensaje */
    LaunchedEffect(show) {
        if (show) {
            snackbarHostState.showSnackbar("Este es un mensaje breve", duration = SnackbarDuration.Short)
            show = false
        }
    }
}

@Composable
fun TabRowControl() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Pestaña 1", "Pestaña 2", "Pestaña 3")

    Column {
        Text("Uso del TabRow", style = MaterialTheme.typography.labelLarge)
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text("Contenido de ${tabs[selectedTab]}", modifier = Modifier.padding(8.dp))
    }
}

@Composable
fun DropdownMenuControl() {
    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf("A") }

    Column {
        Text("Uso del DropDownMenu", style = MaterialTheme.typography.labelLarge)
        Box {
            Button(onClick = { expanded = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Green,
                    contentColor = Color.Blue
                )
            ) {
                Text(selectedText)
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(text = { Text("A") }, onClick = {
                    selectedText = "A"
                    expanded = false
                })
                DropdownMenuItem(text = { Text("B") }, onClick = {
                    selectedText = "B"
                    expanded = false
                })
            }
        }
    }
}



@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerControl() {
    Text("Uso del Pager", style = MaterialTheme.typography.labelLarge)
    val pagerState = rememberPagerState { 3 }
    HorizontalPager(
        state = pagerState,
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
    ) { page ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    when (page) {
                        0 -> Color.Red
                        1 -> Color.Green
                        else -> Color.Blue
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("Página $page", color = Color.Black)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleScaffoldExample() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Ejemplo Scaffold") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Acción */ }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        },
        content = { paddingValues ->
            Column(modifier = Modifier.padding(paddingValues).padding(16.dp)) {
                Text("Contenido")
            }
        }
    )
}

/* @Composable
fun AllComponentsView() {
    PMLab04Theme {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            item { Text("Exploración de Componentes", style = MaterialTheme.typography.titleLarge) }
            item { Divider(modifier = Modifier.padding(vertical = 8.dp)) }

            item { LazyColumnContainer() }
            item { Divider() }

            item { LazyRowContainer() }
            item { Divider() }

            item { GridContainer() }
            item { Divider() }

            item { SurfaceContainer() }
            item { Divider() }

            item { ChipContainer() }
            item { Divider() }

            item { CheckboxControl() }
            item { Divider() }

            item { FloatingActionButtonControl() }
            item { Divider() }

            item { OutlinedTextFieldControl() }
            item { Divider() }

            item { CardControl() }
            item { Divider() }

            item { ImageControl() }
            item { Divider() }

            item { AlertDialogControlFull() }
            item { Divider() }

            item { SnackbarControl() }
            item { Divider() }

            item { TabRowControl() }
            item { Divider() }

            item { DropdownMenuControl() }
            item { Divider() }

            item { PagerControl() }
        }
    }
}
*/

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllComponentsView() {
    PMLab04Theme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Exploración de Componentes") }
                )
            },
        ) { innerPadding ->
            LazyColumn(
                contentPadding = innerPadding,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                item { Divider(modifier = Modifier.padding(vertical = 8.dp)) }

                item { LazyColumnContainer() }
                item { Divider() }

                item { LazyRowContainer() }
                item { Divider() }

                item { GridContainer() }
                item { Divider() }

                item { SurfaceContainer() }
                item { Divider() }

                item { ChipContainer() }
                item { Divider() }

                item { CheckboxControl() }
                item { Divider() }

                item { FloatingActionButtonControl() } // <- puedes quitar esta si ya tienes un FAB
                item { Divider() }

                item { OutlinedTextFieldControl() }
                item { Divider() }

                item { CardControl() }
                item { Divider() }

                item { ImageControl() }
                item { Divider() }

                item { AlertDialogControlFull() }
                item { Divider() }

                item { SnackbarControl() }
                item { Divider() }

                item { TabRowControl() }
                item { Divider() }

                item { DropdownMenuControl() }
                item { Divider() }

                item { PagerControl() }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AllComponentsPreview() {
    AllComponentsView()
}