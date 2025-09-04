package com.example.spacefinder.ui.theme.screens.property



import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.example.spacefinder.data.PropertyViewModel
import com.example.spacefinder.models.Property


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertyListScreen(navController: NavHostController) {
    val context = LocalContext.current
    val propertyViewModel = PropertyViewModel(navController, context)

    val property = remember { mutableStateOf(Property("", "", "", "", "")) }
    val properties = remember { mutableStateListOf<Property>() }

    // Load all properties from Firebase
    LaunchedEffect(Unit) {
        propertyViewModel. allProperties(property, properties)
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Available Properties") })
        }
    ) { paddingValues ->
        LazyColumn(contentPadding = paddingValues) {
            items(properties) { propertyItem ->
                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        // Property Image
                        Image(
                            painter = rememberAsyncImagePainter(propertyItem.imageUrl),
                            contentDescription = "Property Image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .padding(bottom = 8.dp),
                            contentScale = ContentScale.Crop
                        )

                        Text(
                            text = propertyItem.title,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(text = "Price: ${propertyItem.price}", style = MaterialTheme.typography.bodyLarge)
                        Text(text = "Location: ${propertyItem.location}", style = MaterialTheme.typography.bodyMedium)
                        Text(text = propertyItem.description, style = MaterialTheme.typography.bodySmall)

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Delete
                            Text(
                                text = "Delete",
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier
                                    .padding(8.dp)
                                    .clickable {
                                        propertyViewModel.deleteProperty(propertyItem.id)
                                    }
                            )

                            // Update
                            Text(
                                text = "Update",
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .padding(8.dp)
                                    .clickable {
//                                        navController.navigate("$ROUTE_UPDATE_PROPERTY/${propertyItem.id}")
                                    }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewPropertyListScreen() {
    PropertyListScreen(rememberNavController())
}
