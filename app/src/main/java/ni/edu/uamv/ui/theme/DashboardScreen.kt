package ni.edu.uamv.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class Project(
    val title: String,
    val category: String,
    val software: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {

    val categories = listOf("Todo", "Branding", "Ilustración", "UX/UI")
    var selectedCategory by remember { mutableStateOf("Todo") }

    val projects = listOf(
        Project("Rediseño Kola Shaler", "Branding", "Illustrator"),
        Project("App Fitness UI", "UX/UI", "Figma"),
        Project("Ilustración Cyberpunk", "Ilustración", "Photoshop")
    )

    Scaffold(
        containerColor = NegroMate,

        // 🔝 TOP BAR SIMPLE (SIN ICONOS)
        topBar = {
            TopAppBar(
                title = {
                    Text("Mis Proyectos", color = GrisHumo)
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NegroMate
                )
            )
        },

        // ➕ FAB SIN ICONO (solo texto)
        floatingActionButton = {
            FloatingActionButton(
                onClick = {},
                containerColor = VioletaElectrico
            ) {
                Text("+", color = Color.White)
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            // 🎯 FILTROS SIMPLES
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                categories.forEach { category ->
                    Button(
                        onClick = { selectedCategory = category },
                        modifier = Modifier.padding(end = 8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedCategory == category)
                                VioletaElectrico
                            else
                                GrisOscuro
                        )
                    ) {
                        Text(category, color = GrisHumo)
                    }
                }
            }

            // 📜 LISTA
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(projects.filter {
                    selectedCategory == "Todo" || it.category == selectedCategory
                }) { project ->
                    ProjectCard(project)
                }
            }
        }
    }
}

@Composable
fun ProjectCard(project: Project) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .shadow(6.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = GrisOscuro)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            // 🖼️ "Imagen falsa" (solo caja para simular)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(Color.DarkGray, RoundedCornerShape(16.dp))
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 🏷️ NOMBRE
            Text(
                text = project.title,
                color = GrisHumo,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(4.dp))

            // ⚡ SOFTWARE
            Text(
                text = project.software,
                color = VioletaElectrico,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}