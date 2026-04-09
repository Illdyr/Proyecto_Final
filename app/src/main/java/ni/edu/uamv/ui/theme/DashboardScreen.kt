package ni.edu.uamv.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


data class Project(
    val title: String,
    val description: String
)

@Composable
fun DashboardScreen() {

    val projects = listOf(
        Project("App UI Redesign", "Rediseño de interfaz moderna"),
        Project("Portfolio Web", "Sitio personal interactivo"),
        Project("Logo Branding", "Diseño de marca minimalista"),
        Project("Mobile UX Kit", "Sistema de componentes")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NegroMate)
            .padding(16.dp)
    ) {

        Text(
            text = "Proyectos Recientes",
            style = MaterialTheme.typography.titleLarge,
            color = GrisHumo
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(projects) { project ->
                ProjectCard(project)
            }
        }
    }
}

@Composable
fun ProjectCard(project: Project) {
    Card(
        colors = CardDefaults.cardColors(containerColor = GrisOscuro),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        border = BorderStroke(1.dp, VioletaElectrico)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = project.title,
                color = GrisHumo,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = project.description,
                color = Color.Gray,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { /* navegación simulada */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = VioletaElectrico
                )
            ) {
                Text("Ver Proyecto")
            }
        }
    }
}