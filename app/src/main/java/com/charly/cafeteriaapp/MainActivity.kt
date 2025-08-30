package com.charly.cafeteriaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.charly.cafeteriaapp.model.Product
import com.charly.cafeteriaapp.ui.theme.CafeteriaAppTheme // Importa el tema de Compose
import com.charly.cafeteriaapp.R // Importa R para acceder a los recursos

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CafeteriaAppTheme {
                // Un Surface es un contenedor que usa el color de fondo del tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Contenido de la app
                    CafeteriaMenuScreen()
                }
            }
        }
    }
}

// Composable principal para la pantalla del menú de la cafetería
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CafeteriaMenuScreen() {
    val productList = listOf(
        // Asegúrate de que los nombres de los recursos coincidan con tus archivos en res/drawable
        Product("1", "Lomo saltado", "Jugoso lomo salteado con cebolla y tomate", 8.00, R.drawable.lomo_saltado),
        Product("2", "Capuchino", "Espresso con leche espumada", 3.20, R.drawable.capuchino),
        Product("3", "Latte", "Café con leche suave", 3.00, R.drawable.latte),
        Product("4", "Té Verde", "Té verde orgánico", 2.00, R.drawable.te_verde),
        Product("5", "Jugo de Naranja", "Jugo natural recién exprimido", 3.50, R.drawable.jugo_naranja),
        Product("6", "Sándwich de Jamón y Queso", "Sándwich clásico", 4.00, R.drawable.sandwich),
        Product("7", "Croissant", "Delicioso croissant francés", 2.80, R.drawable.croissant),
        Product("8", "Muffin de Chocolate", "Muffin suave con chispas de chocolate", 3.00, R.drawable.muffin)
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Menú de la Cafetería",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 8.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(productList) { product ->
                ProductCard(product = product)
            }
        }
    }
}

// Composable para mostrar cada tarjeta de producto
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductCard(product: Product) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // IMAGEN REAL del producto
            Image(
                painter = painterResource(id = product.imageResId),
                contentDescription = product.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp)) // Ajusta la forma de la imagen si lo deseas
            )

            Spacer(Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = product.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = "$%.2f".format(product.price),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

// Preview para la pantalla del menú
@Preview(showBackground = true)
@Composable
fun CafeteriaMenuScreenPreview() {
    CafeteriaAppTheme {
        CafeteriaMenuScreen()
    }
}