package com.example.spacefinder.ui.theme.screens.home

import androidx.compose.ui.graphics.Color




import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.spacefinder.data.PropertyViewModel
import com.example.spacefinder.models.Property


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertydisplayScreen(
    navController: NavHostController,

) {
    val context = LocalContext.current
    val propertyViewModel= PropertyViewModel(navController, context)
    val property = remember { mutableStateOf(Property("", "", "",
        "", "", "", "")) }
    val properties = remember { mutableStateListOf<Property>() }

    // Fetch properties from Firebase
    LaunchedEffect(Unit) {
        propertyViewModel.allProperties(property, properties)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Property List", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF4CAF50),
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            contentPadding = paddingValues,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(12.dp)
        ) {
            items(properties) { propertyItem ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            // Navigate to details later if you want
                        },
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(6.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // Property Image
                        Image(
                            painter = rememberAsyncImagePainter(propertyItem.imageUrl),
                            contentDescription = "Property Image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp),
                            contentScale = ContentScale.Crop
                        )

                        // Property Info
                        Text(text = propertyItem.title, style = MaterialTheme.typography.titleMedium)
                        Text(text = "Price: ${propertyItem.price}")
                        Text(text = "Location: ${propertyItem.location}")
                        Text(text = "Category: ${propertyItem.category}")

                        Spacer(modifier = Modifier.height(8.dp))

                        // Actions Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            TextButton(onClick = {
                                propertyViewModel.deleteProperty(propertyItem.id)
                            }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                                Spacer(Modifier.width(4.dp))
                                Text("Delete", color = MaterialTheme.colorScheme.error)
                            }

                            TextButton(onClick = {
                                //navController.navigate("$ROUTE_UPDATEPROPERTY/${propertyItem.id}")
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = "Update", tint = Color(0xFF4CAF50))
                                Spacer(Modifier.width(4.dp))
                                Text("Update", color = Color(0xFF4CAF50))
                            }
                        }
                    }
                }
            }
        }
    }
}
