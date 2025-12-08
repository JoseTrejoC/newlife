<?php

namespace App\Http\Controllers;

use App\Models\Pet;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Storage;
use Illuminate\Support\Facades\Log;

class PetController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index(Request $request)
    {
        $query = Pet::query();

        // Búsqueda por nombre
        if ($search = $request->query('search')) {
            $query->where('name', 'like', "%{$search}%");
        }

        // Filtros
        if ($category = $request->query('category')) {
            $query->where('category', $category);
        }
        if ($size = $request->query('size')) {
            $query->where('size', $size);
        }
        if ($sex = $request->query('sex')) {
            $query->where('sex', $sex);
        }
        if ($ageCategory = $request->query('age_category')) {
            $query->where('age_category', $ageCategory);
        }

        $pets = $query->orderBy('created_at', 'desc')->get();

        return response()->json($pets);
    }

    // POST /api/pets
    public function store(Request $request)
    {
        $data = $this->validatePet($request);
        $data['user_id'] = Auth::id();
        $pet = Pet::create($data);

        return response()->json([
            'message' => 'Mascota creada correctamente',
            'pet' => $pet,
        ], 201);
    }

    // GET /api/pets/{pet}
    public function show(Pet $pet)
    {
        return response()->json($pet);
    }

    // PUT/PATCH /api/pets/{pet}
    public function update(Request $request, Pet $pet)
    {
        // Opcional: asegurar que solo el dueño puede editar
        if ($pet->user_id !== Auth::id()) {
            return response()->json(['message' => 'No tienes permiso para actualizar esta mascota'], 403);
        }

        $data = $this->validatePet($request);
        $pet->update($data);

        return response()->json([
            'message' => 'Mascota actualizada correctamente',
            'pet' => $pet,
        ]);
    }

    // DELETE /api/pets/{pet}
    public function destroy(Pet $pet)
    {
        if ($pet->user_id !== Auth::id()) {
            return response()->json(['message' => 'No tienes permiso para eliminar esta mascota'], 403);
        }

        $pet->delete();

        return response()->json([
            'message' => 'Mascota eliminada correctamente',
        ]);
    }

    private function validatePet(Request $request): array
    {
        return $request->validate([
            'name' => ['required', 'string', 'min:2'],
            'age' => ['required', 'integer', 'min:0', 'max:30'],
            'breed' => ['required', 'string'],
            'category' => ['required', 'string'],
            'description' => ['nullable', 'string'],
            'size' => ['required', 'string'],
            'sex' => ['required', 'string'],
            'age_category' => ['required', 'string'],
            'color' => ['nullable', 'string'],
            'location' => ['nullable', 'string'],
            'image_url' => ['nullable', 'string'],
        ]);
    }

    public function uploadPhoto(Request $request, Pet $pet)
    {
        $request->validate([
            'image' => 'required|image|mimes:jpeg,png,jpg,gif|max:10240', // 10MB máximo
        ]);

        try {
            // Eliminar imagen anterior si existe
            if ($pet->image_url) {
                $oldPath = str_replace('/storage/', '', $pet->image_url);
                if (Storage::disk('public')->exists($oldPath)) {
                    Storage::disk('public')->delete($oldPath);
                }
            }

            $file = $request->file('image');

            // Detectar tipo de imagen
            $imageInfo = getimagesize($file->getRealPath());
            $mimeType = $imageInfo['mime'];

            // Crear imagen desde el archivo según su tipo
            switch ($mimeType) {
                case 'image/jpeg':
                    $sourceImage = imagecreatefromjpeg($file->getRealPath());
                    break;
                case 'image/png':
                    $sourceImage = imagecreatefrompng($file->getRealPath());
                    break;
                case 'image/gif':
                    $sourceImage = imagecreatefromgif($file->getRealPath());
                    break;
                default:
                    return response()->json(['error' => 'Tipo de imagen no soportado'], 400);
            }

            if (!$sourceImage) {
                return response()->json(['error' => 'No se pudo procesar la imagen'], 400);
            }

            // Obtener dimensiones originales
            $originalWidth = imagesx($sourceImage);
            $originalHeight = imagesy($sourceImage);

            // Calcular nuevas dimensiones (máximo 800px de ancho/alto)
            $maxSize = 800;

            if ($originalWidth > $originalHeight) {
                // Imagen horizontal
                if ($originalWidth > $maxSize) {
                    $newWidth = $maxSize;
                    $newHeight = intval(($originalHeight / $originalWidth) * $newWidth);
                } else {
                    $newWidth = $originalWidth;
                    $newHeight = $originalHeight;
                }
            } else {
                // Imagen vertical o cuadrada
                if ($originalHeight > $maxSize) {
                    $newHeight = $maxSize;
                    $newWidth = intval(($originalWidth / $originalHeight) * $newHeight);
                } else {
                    $newWidth = $originalWidth;
                    $newHeight = $originalHeight;
                }
            }

            // Crear imagen redimensionada
            $resizedImage = imagecreatetruecolor($newWidth, $newHeight);

            // Preservar transparencia para PNG
            if ($mimeType === 'image/png') {
                imagealphablending($resizedImage, false);
                imagesavealpha($resizedImage, true);
                $transparent = imagecolorallocatealpha($resizedImage, 255, 255, 255, 127);
                imagefilledrectangle($resizedImage, 0, 0, $newWidth, $newHeight, $transparent);
            }

            imagecopyresampled(
                $resizedImage,
                $sourceImage,
                0,
                0,
                0,
                0,
                $newWidth,
                $newHeight,
                $originalWidth,
                $originalHeight
            );

            // Crear directorio si no existe
            $directory = storage_path('app/public/pets');
            if (!file_exists($directory)) {
                mkdir($directory, 0755, true);
            }

            // Generar nombre único
            $filename = uniqid() . '_' . time() . '.jpg';
            $fullPath = $directory . '/' . $filename;

            // Guardar como JPG con 85% de calidad (buen balance calidad/tamaño)
            imagejpeg($resizedImage, $fullPath, 85);

            // Liberar memoria
            imagedestroy($sourceImage);
            imagedestroy($resizedImage);

            // Guardar ruta en BD
            $pet->image_url = '/storage/pets/' . $filename;
            $pet->save();

            return response()->json([
                'message' => 'Foto subida correctamente',
                'pet' => $pet,
            ], 200);

        } catch (\Exception $e) {
            Log::error('Error al subir foto: ' . $e->getMessage());

            return response()->json([
                'error' => 'Error al procesar la imagen',
                'details' => $e->getMessage()
            ], 500);
        }
    }


    // GET /api/my-pets - Obtener solo MIS mascotas publicadas
    public function myPets()
    {
        $pets = Pet::where('user_id', Auth::id())
            ->orderBy('created_at', 'desc')
            ->get();

        return response()->json($pets);
    }

    // GET /api/pets/{pet}/requests - Ver solicitudes para MI mascota
    public function petRequests(Pet $pet)
    {
        // Verificar que la mascota sea del usuario actual
        if ($pet->user_id !== Auth::id()) {
            return response()->json(['message' => 'No autorizado'], 403);
        }

        $requests = $pet->adoptionRequests()
            ->with('user')
            ->orderBy('created_at', 'desc')
            ->get();

        return response()->json($requests->map(function ($request) {
            return [
                'id' => $request->id,
                'user_name' => $request->user->name,
                'user_email' => $request->user->email,
                'status' => $request->status,
                'created_at' => $request->created_at->format('d/m/Y'),
            ];
        }));
    }

}
