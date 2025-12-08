<?php

namespace App\Http\Controllers;

use App\Models\AdoptionRequest;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;

class AdoptionRequestController extends Controller
{
    // GET /api/adoption-requests - Listar mis solicitudes
    public function index()
    {
        $requests = AdoptionRequest::with('pet')
            ->where('user_id', Auth::id())
            ->orderBy('created_at', 'desc')
            ->get();

        return response()->json($requests->map(function ($request) {
            return [
                'id' => $request->id,
                'pet_id' => $request->pet_id,
                'pet_name' => $request->pet->name,
                'pet_image_url' => $request->pet->image_url,
                'status' => $request->status,
                'created_at' => $request->created_at->format('d/m/Y'),
            ];
        }));
    }

    // POST /api/adoption-requests - Crear solicitud
    public function store(Request $request)
    {
        $request->validate([
            'pet_id' => 'required|exists:pets,id',
        ]);

        // Verificar que no exista ya una solicitud
        $existing = AdoptionRequest::where('user_id', Auth::id())
            ->where('pet_id', $request->pet_id)
            ->first();

        if ($existing) {
            return response()->json([
                'message' => 'Ya tienes una solicitud para esta mascota'
            ], 400);
        }

        $adoptionRequest = AdoptionRequest::create([
            'user_id' => Auth::id(),
            'pet_id' => $request->pet_id,
            'status' => 'pending',
        ]);

        return response()->json([
            'message' => 'Solicitud creada correctamente',
            'request' => $adoptionRequest,
        ], 201);
    }

    // DELETE /api/adoption-requests/{id} - Eliminar solicitud
    public function destroy($id)
    {
        $request = AdoptionRequest::findOrFail($id);

        // Verificar que la solicitud pertenece al usuario actual
        if ($request->user_id !== Auth::id()) {
            return response()->json(['message' => 'No autorizado'], 403);
        }

        $request->delete();

        return response()->json([
            'message' => 'Solicitud eliminada correctamente',
        ]);
    }

    // GET /api/my-pet-requests - IDs de mascotas que ya solicité
    public function myPetIds()
    {
        $petIds = AdoptionRequest::where('user_id', Auth::id())
            ->pluck('pet_id');

        return response()->json($petIds);
    }

    // PATCH /api/adoption-requests/{id}/status - Aceptar o rechazar
    public function updateStatus(Request $request, $id)
    {
        $adoptionRequest = AdoptionRequest::findOrFail($id);

        // Verificar que la mascota sea del usuario actual
        if ($adoptionRequest->pet->user_id !== Auth::id()) {
            return response()->json(['message' => 'No autorizado'], 403);
        }

        $request->validate([
            'status' => 'required|in:accepted,rejected',
        ]);

        $adoptionRequest->status = $request->status;
        $adoptionRequest->save();

        return response()->json([
            'message' => 'Estado actualizado correctamente',
            'request' => $adoptionRequest,
        ]);
    }

}
