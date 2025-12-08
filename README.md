# 📱 NewLife --- Aplicación Móvil con Backend en Laravel

## 📘 Descripción del Proyecto

**NewLife** es una aplicación móvil desarrollada en **Android Studio con
Kotlin + Jetpack Compose**, acompañada de un **backend construido en PHP
Laravel**.\
El objetivo del proyecto es ofrecer una solución completa que combine
una interfaz moderna con servicios API robustos.

La app se conecta directamente con una API propia que gestiona la
información, los usuarios, y la lógica del sistema.

------------------------------------------------------------------------

## 🧩 Tecnologías Utilizadas

### **Frontend (App móvil)**

-   Android Studio\
-   Kotlin\
-   Jetpack Compose\
-   MVVM (si aplica en tu proyecto)\
-   Retrofit / Volley (si aplica)\
-   ViewModel + LiveData / StateFlow (según tu proyecto)

### **Backend (API)**

-   PHP 8+\
-   Laravel 10+\
-   MySQL / MariaDB\
-   Controladores REST\
-   Rutas API dedicadas

------------------------------------------------------------------------

## 📦 Estructura del Repositorio

    /newlife            -> Proyecto Android (frontend)
    /newlife-api        -> Proyecto Laravel (backend)
    README.md           -> Información del proyecto

------------------------------------------------------------------------

## 🚀 Instalación y Ejecución

### **1. Ejecutar la App (Android)**

1.  Abre *Android Studio*\

2.  Selecciona **Open Project**\

3.  Carga la carpeta:

        /newlife

4.  Conecta un dispositivo o usa un emulador\

5.  Ejecuta con ▶️ *Run*

------------------------------------------------------------------------

### **2. Ejecutar el Backend (Laravel API)**

#### 🛠️ Requisitos

-   PHP 8+\
-   Composer\
-   MySQL\
-   Extensiones comunes de Laravel

#### 📌 Pasos

1.  Abre una terminal en:

        /newlife-api

2.  Instala dependencias:

    ``` bash
    composer install
    ```

3.  Crea archivo de entorno:

    ``` bash
    cp .env.example .env
    ```

4.  Genera la clave del proyecto:

    ``` bash
    php artisan key:generate
    ```

5.  Configura la base de datos en `.env`

6.  Ejecuta las migraciones:

    ``` bash
    php artisan migrate
    ```

7.  Inicia el servidor:

    ``` bash
    php artisan serve
    ```

Tu API estará disponible en:\
👉 **http://127.0.0.1:8000**

------------------------------------------------------------------------

## 🎥 Video de demostración

Puedes ver la demostración del proyecto aquí:

👉 **[Ver video en Google
Drive](https://drive.google.com/file/d/1IK5STQVU7BshPEr8ktxSbIBZzD6v4LaK/view?usp=sharing)**

------------------------------------------------------------------------

## 👨‍💻 Equipo de Desarrollo

  Nombre                                        Rol
  --------------------------------------------- ---------------
  **Jorge Mendoza Osorio**                      Desarrollador
  **José Miguel Trejo Casablanca**              Desarrollador
  **Juan Miguel Trejo Casablanca**              Desarrollador
  **Christoper Alexander Balandrano Delgado**   Desarrollador

------------------------------------------------------------------------

## 📄 Licencia

Este proyecto es únicamente para fines académicos y de aprendizaje.
