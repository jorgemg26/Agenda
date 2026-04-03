# 📋 Task Manager - Android

Android application developed in Java that allows users to manage tasks in a simple way using SQLite as a local database and RecyclerView to display data on screen.

## Features

* Create tasks with name and automatic date/time
* Display stored tasks in a list
* Delete tasks
* Input validation (no empty tasks allowed)
* Data persistence using SQLite

## Architecture

The project follows a layered architecture to ensure separation of concerns:

* **Model** → Represents the data (`Tarea`)
* **Repository** → Handles database access (`SQLite`)
* **Service** → Handles validation and business logic
* **Adapter** → Connects data with RecyclerView (UI)
* **MainActivity** → Main controller of the app

## 🛠️ Technologies used

* Java
* Android SDK
* SQLite
* RecyclerView
* XML (layouts)

## 📱 How it works

1. The user enters a task in the form
2. The input is validated
3. The task is stored in the database
4. The list is updated on screen
5. Tasks can be deleted using a button

## 🧠 Concepts applied

* Layered architecture
* CRUD operations with SQLite
* RecyclerView and Adapter usage
* Event handling (listeners)
* Separation of concerns
