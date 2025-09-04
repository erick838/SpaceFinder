package com.example.spacefinder.ui.theme.screens.property

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.spacefinder.data.PropertyViewModel
import com.example.spacefinder.models.Property

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertyDetailsScreen(
    navController: NavHostController,
    property: Property,
    propertyViewModel: PropertyViewModel
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(property.title) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // Delete Button
                Button(
                    onClick = {
                        propertyViewModel.deleteProperty(property.id)
                        navController.popBackStack() // go back after delete
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete")
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Delete")
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Edit Button
                Button(
                    onClick = {
                        // Navigate to update screen (add your route here)
                        // navController.navigate("update_property/${property.id}")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit")
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Edit")
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.Start
        ) {
            // Image
            Image(
                painter = rememberAsyncImagePainter(
                    model = property.imageUrl.ifEmpty { "https://via.placeholder.com/600" }
                ),
                contentDescription = "Property Image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )

            // Property Info
            Text(text = property.title, style = MaterialTheme.typography.headlineSmall)
            Divider()
            Text(text = "Price: ${property.price}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Location: ${property.location}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Category: ${property.category}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Description:", style = MaterialTheme.typography.titleMedium)
            Text(text = property.description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
