package com.example.hospitalmanagementsystemmorn.ui.theme.screens.register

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.hospitalmanagementsystemmorn.R
import com.example.hospitalmanagementsystemmorn.navigation.ROUTE_LOGIN

@Composable
fun RegisterScreen(navController: NavController){
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    Box(modifier = Modifier.fillMaxSize()){
        Image(
            painter = painterResource(id = R.drawable.pic),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.7f))
        )

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(horizontal = 16.dp)
            ,

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.Gray, CircleShape)
                    .shadow(4.dp,CircleShape)
            )
            Text(text = "Register Here",
                fontSize =32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Red,
                modifier = Modifier.padding(10.dp)
            )
            OutlinedTextField(value = username,
                onValueChange = {username=it},
                label = {
                    Text(text = "Enter Username",
                    )
                  },colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color.Red,
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.Gray
                ),
                placeholder = {Text(text = "Please Enter Username",color = Color.White  )
               },
                leadingIcon = { Icon(Icons.Default.Person,contentDescription = null) },
            )
            OutlinedTextField(
                value = email,
                onValueChange = {email=it},
                label = { Text(text = "Enter Email",
                    ) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color.Red,
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.Gray
                ),
                placeholder = {Text(text = "Please Enter Email",color = Color.White)},
                leadingIcon = {Icon(Icons.Default.Email,contentDescription = null)}
            )
            OutlinedTextField(
                value=password,
                onValueChange = {password=it},
                label = { Text(text = "Enter Password",
                 )
                        },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color.Red,
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.Gray
                ),
                placeholder = {
                    Text(text = "Please Enter Password",
                        color = Color.White)},
                leadingIcon = {Icon(Icons.Default.Lock,contentDescription = null)}
            )
            OutlinedTextField(
                value=confirmPassword,
                onValueChange = {confirmPassword=it},
                label = { Text(text = "Confirm Password",
                   )},
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,

                    unfocusedTextColor = Color.White,
                    cursorColor = Color.Red,
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.Gray
                ),
                placeholder = {Text(text = "Please Confirm Password",color = Color.White)},
                leadingIcon = {Icon(Icons.Default.Check,contentDescription = null)}
            )
            Button(onClick = {}) {
                Text(text = "Register")
            }
            Row() {
                Text(text = "Already Registered?", color = Color.Cyan)
                Spacer(modifier = Modifier.width(5.dp))
                Text(text="Login Here",
                    color = Color.Green,
                    modifier = Modifier.clickable {
                        navController.navigate(ROUTE_LOGIN)
                    }) }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegisterScreenPreview() {
    RegisterScreen(rememberNavController())
}
