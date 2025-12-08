<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\PetController;
use App\Http\Controllers\AuthController;
use App\Http\Controllers\AdoptionRequestController;

// Ruta de prueba (pública)
Route::get('/test', function () {
    return response()->json(['message' => 'OK']);
});

// ✅ Rutas públicas de autenticación (SIN auth:sanctum)
Route::post('/register', [AuthController::class, 'register']);
Route::post('/login', [AuthController::class, 'login']);
Route::post('/recover-password', [AuthController::class, 'recoverPassword']); // ✅ MOVIDO AQUÍ

// Rutas protegidas por token
Route::middleware('auth:sanctum')->group(function () {
    // Autenticación
    Route::post('/logout', [AuthController::class, 'logout']);
    Route::get('/me', [AuthController::class, 'me']);
    Route::get('/user', function (Request $request) {
        return $request->user();
    });

    // Mascotas
    Route::apiResource('pets', PetController::class);
    Route::post('/pets/{pet}/photo', [PetController::class, 'uploadPhoto']);

    // Solicitudes de adopción
    Route::get('/adoption-requests', [AdoptionRequestController::class, 'index']);
    Route::post('/adoption-requests', [AdoptionRequestController::class, 'store']);
    Route::delete('/adoption-requests/{id}', [AdoptionRequestController::class, 'destroy']);
    Route::get('/my-pet-requests', [AdoptionRequestController::class, 'myPetIds']);

    // Mis mascotas publicadas
    Route::get('/my-pets', [PetController::class, 'myPets']);

    // Ver solicitudes de mi mascota
    Route::get('/pets/{pet}/requests', [PetController::class, 'petRequests']);

    // Aceptar/rechazar solicitud
    Route::patch('/adoption-requests/{id}/status', [AdoptionRequestController::class, 'updateStatus']);
});
