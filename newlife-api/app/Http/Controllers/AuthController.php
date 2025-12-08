<?php

namespace App\Http\Controllers;

use App\Models\User;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Hash;
use Illuminate\Validation\ValidationException;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Log;

class AuthController extends Controller
{
    public function register(Request $request)
    {
        // ✅ LOG: Ver qué datos llegan
        Log::info('REGISTER - Datos recibidos:', $request->all());

        $validated = $request->validate([
            'username' => [
                'required',
                'string',
                'min:5',
                'max:12',
                'regex:/^[A-Za-z0-9_]+$/',
                'unique:users,username'
            ],
            'email' => [
                'required',
                'string',
                'email',
                'min:5',
                'max:254',
                'unique:users,email'
            ],
            'password' => [
                'required',
                'string',
                'min:8',
                'max:12',
                'regex:/^[A-Za-z0-9]+$/'
            ],
        ], [
            // Mensajes personalizados para username
            'username.required' => 'El usuario es obligatorio',
            'username.min' => 'El usuario debe tener al menos 5 caracteres',
            'username.max' => 'El usuario no puede tener más de 12 caracteres',
            'username.regex' => 'El usuario solo puede contener letras, números y guión bajo',
            'username.unique' => 'El nombre de usuario ya está en uso',

            // Mensajes personalizados para email
            'email.required' => 'El correo es obligatorio',
            'email.email' => 'El correo electrónico no es válido',
            'email.min' => 'El correo es demasiado corto',
            'email.max' => 'El correo no puede tener más de 254 caracteres',
            'email.unique' => 'El correo electrónico ya está registrado',

            // Mensajes personalizados para password
            'password.required' => 'La contraseña es obligatoria',
            'password.min' => 'La contraseña debe tener al menos 8 caracteres',
            'password.max' => 'La contraseña no puede tener más de 12 caracteres',
            'password.regex' => 'La contraseña solo puede contener letras y números',
        ]);

        $user = User::create([
            'username' => $validated['username'],
            'email' => $validated['email'],
            'password' => Hash::make($validated['password']),
        ]);

        $token = $user->createToken('mobile-token')->plainTextToken;

        Log::info('REGISTER - Usuario creado exitosamente:', ['user_id' => $user->id]);

        return response()->json([
            'message' => 'Usuario registrado correctamente',
            'user' => $user,
            'token' => $token,
        ], 201);
    }

    public function login(Request $request)
    {
        // ✅ LOG: Ver qué datos llegan
        Log::info('LOGIN - Datos recibidos:', $request->all());

        $validated = $request->validate([
            'username' => [
                'required',
                'string',
                'min:5',
                'max:12'
            ],
            'password' => [
                'required',
                'string',
                'min:8',
                'max:12'
            ],
        ], [
            'username.required' => 'El usuario es obligatorio',
            'username.min' => 'El usuario debe tener al menos 5 caracteres',
            'username.max' => 'El usuario no puede tener más de 12 caracteres',
            'password.required' => 'La contraseña es obligatoria',
            'password.min' => 'La contraseña debe tener al menos 8 caracteres',
            'password.max' => 'La contraseña no puede tener más de 12 caracteres',
        ]);

        Log::info('LOGIN - Buscando usuario:', ['username' => $validated['username']]);

        $user = User::where('username', $validated['username'])->first();

        Log::info('LOGIN - Usuario encontrado:', ['existe' => $user ? 'SI' : 'NO', 'user_id' => $user?->id]);

        // Usuario no existe
        if (!$user) {
            Log::warning('LOGIN - Usuario no existe:', ['username' => $validated['username']]);
            return response()->json([
                'message' => 'El usuario no existe',
            ], 404);
        }

        // Contraseña incorrecta
        if (!Hash::check($validated['password'], $user->password)) {
            Log::warning('LOGIN - Contraseña incorrecta:', ['username' => $validated['username']]);
            return response()->json([
                'message' => 'La contraseña es incorrecta',
            ], 401);
        }

        // Opcional: revocar tokens previos para un solo dispositivo
        $user->tokens()->delete();

        $token = $user->createToken('mobile-token')->plainTextToken;

        Log::info('LOGIN - Inicio de sesión exitoso:', ['user_id' => $user->id]);

        return response()->json([
            'message' => 'Inicio de sesión correcto',
            'user' => $user,
            'token' => $token,
        ]);
    }

    public function logout(Request $request)
    {
        // Elimina solo el token actual
        $request->user()->currentAccessToken()->delete();

        Log::info('LOGOUT - Sesión cerrada:', ['user_id' => $request->user()->id]);

        return response()->json([
            'message' => 'Sesión cerrada correctamente',
        ]);
    }

    public function me(Request $request)
    {
        return response()->json($request->user());
    }

    public function recoverPassword(Request $request)
    {
        // ✅ LOG: Ver qué datos llegan
        Log::info('RECOVER - Datos recibidos:', $request->all());

        $validated = $request->validate([
            'email' => [
                'required',
                'string',
                'email',
                'min:5',
                'max:254'
            ],
        ], [
            'email.required' => 'El correo es obligatorio',
            'email.email' => 'El correo electrónico no es válido',
            'email.min' => 'El correo es demasiado corto',
            'email.max' => 'El correo no puede tener más de 254 caracteres',
        ]);

        Log::info('RECOVER - Buscando email:', ['email' => $validated['email']]);

        // Verificar que el correo existe
        $user = User::where('email', $validated['email'])->first();

        Log::info('RECOVER - Usuario encontrado:', ['existe' => $user ? 'SI' : 'NO', 'user_id' => $user?->id]);

        if (!$user) {
            Log::warning('RECOVER - Correo no registrado:', ['email' => $validated['email']]);
            return response()->json([
                'message' => 'El correo no está registrado',
            ], 404);
        }

        // Aquí implementarías el envío del código por email
        // Por ahora solo simulamos el éxito
        // TODO: Implementar envío de email con código de recuperación

        Log::info('RECOVER - Código enviado exitosamente:', ['user_id' => $user->id]);

        return response()->json([
            'message' => 'Código de recuperación enviado exitosamente',
        ], 200);
    }
}
