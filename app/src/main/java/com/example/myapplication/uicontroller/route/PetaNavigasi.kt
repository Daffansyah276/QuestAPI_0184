package com.example.myapplication.uicontroller.route

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication.uicontroller.view.DetailsSiswaScreen
import com.example.myapplication.uicontroller.view.EditSiswaScreen
import com.example.myapplication.uicontroller.view.EntrySiswaScreen
import com.example.myapplication.uicontroller.view.HomeScreen

@Composable
fun DataSiswaApp(navController: NavHostController = rememberNavController(), modifier: Modifier = Modifier) {
    HostNavigasi(navController = navController, modifier = modifier)
}

