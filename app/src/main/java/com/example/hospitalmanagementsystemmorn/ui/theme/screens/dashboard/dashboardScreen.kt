package com.example.hospitalmanagementsystemmorn.ui.theme.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.hospitalmanagementsystemmorn.data.AuthViewModel
import com.example.hospitalmanagementsystemmorn.navigation.ROUTE_LOGIN
import com.google.firebase.auth.FirebaseAuth




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController) {
    val selectedItem = remember { mutableStateOf(0)
       }
    val context = LocalContext.current
    val authViewModel = AuthViewModel()
    val auth = FirebaseAuth.getInstance()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("EduAfya Hospital") },
                actions = {
                    IconButton(
                        onClick = {
                            authViewModel.logout(navController, context)
                        }
                    ) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Logout")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.Blue){
                NavigationBarItem(
                    selected = selectedItem.value == 0,
                    onClick = { selectedItem.value = 0 },
                    icon = { Icon(Icons.Filled.Settings, contentDescription = "Settings") },
                    label = { Text(text="Settings") }
)
                NavigationBarItem(
                    selected = selectedItem.value == 1,
                    onClick = { selectedItem.value = 1 },
                    icon = { Icon(Icons.Filled.Email, contentDescription = "Email") },
                    label = { Text(text="Email") }
                )
                NavigationBarItem(
                    selected = selectedItem.value == 2,
                    onClick = { selectedItem.value = 2 },
                    icon = { Icon(Icons.Filled.Person, contentDescription = "Person") },
                    label = { Text(text="Person") }
                )
        }
        }
    )
    {innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Text(text ="Welcome to EduAfya Hospital",
                fontSize = 25.sp,
                color = Color.Blue)
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            )
               {
                Card(modifier = Modifier.size(100.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Blue),
                    elevation = CardDefaults.cardElevation(5.dp),
                    shape = RoundedCornerShape(12.dp)
                )
                {Column(modifier = Modifier.fillMaxSize(),
                    verticalArrangement =Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "120",
                        fontSize = 30.sp,
                        color = Color.White)
                    Text(text = "Patients",
                        fontSize = 20.sp,
                        color = Color.White)
                }}
                Card(modifier = Modifier.size(100.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.Blue),
                        elevation = CardDefaults.cardElevation(5.dp),
                        shape = RoundedCornerShape(12.dp)
                    ){Column(modifier = Modifier.fillMaxSize(),
                        verticalArrangement =Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "120",
                            fontSize = 30.sp,
                            color = Color.White)
                        Text(text = "Patients",
                            fontSize = 20.sp,
                            color = Color.White)}}
                Card(modifier = Modifier.size(100.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.Blue),
                            elevation = CardDefaults.cardElevation(5.dp),
                            shape = RoundedCornerShape(12.dp)
                        )
                        {Column(modifier = Modifier.fillMaxSize(),
                            verticalArrangement =Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "120",
                                fontSize = 30.sp,
                                color = Color.White)
                            Text(text = "Patients",
                                fontSize = 20.sp,
                                color = Color.White)

                        }}
                    }
            Card(
                onClick = {},
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1)),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(16.dp)
            )
            {
                Row(modifier=Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically)
                {
                Icon(Icons.Filled.Person, contentDescription = "Add Patients",
                    tint = Color(0xFF004D40),
                    modifier = Modifier.size( 40.dp))
                    Spacer(modifier=Modifier.width(16.dp))
                Column {
                    Text(text = "Add Patients",
                        fontSize = 18.sp,
                        color = Color.Black)
                    Text(text = "Register new patient details",
                        fontSize = 18.sp,
                        color = Color.Black)

                }
                }
            }
            Card(
                onClick = {},
                modifier = Modifier.padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1)),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(16.dp)
            )
            {
                Row(modifier=Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically)
                {
                    Icon(Icons.Filled.Person, contentDescription = "Add Patients",
                        tint = Color(0xFF004D40),
                        modifier = Modifier.size( 40.dp))
                    Spacer(modifier=Modifier.width(16.dp))
                    Column {
                        Text(text = "Add Patients",
                            fontSize = 18.sp,
                            color = Color.Black)
                        Text(text = "Register new patient details",
                            fontSize = 18.sp,
                            color = Color.Black)

                    }
                }
            }
            Card(
                onClick = {},
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1)),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(16.dp)
            )
            {
                Row(modifier=Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically)
                {
                    Icon(Icons.Filled.Person, contentDescription = "Add Patients",
                        tint = Color(0xFF004D40),
                        modifier = Modifier.size( 40.dp))
                    Spacer(modifier=Modifier.width(16.dp))
                    Column {
                        Text(text = "Add Patients",
                            fontSize = 18.sp,
                            color = Color.Black)
                        Text(text = "Register new patient details",
                            fontSize = 18.sp,
                            color = Color.Black)

                    }
                }
            }
            Card(
                onClick = {},
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1)),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(16.dp)
            )
            {
                Row(modifier=Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically)
                {
                    Icon(Icons.Filled.Person, contentDescription = "Add Patients",
                        tint = Color(0xFF004D40),
                        modifier = Modifier.size( 40.dp))
                    Spacer(modifier=Modifier.width(16.dp))
                    Column {
                        Text(text = "Add Patients",
                            fontSize = 18.sp,
                            color = Color.Black)
                        Text(text = "Register new patient details",
                            fontSize = 18.sp,
                            color = Color.Black)

                    }
                }
            }

                }

                }
            }



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen(rememberNavController())
}