<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration {
    /**
     * Run the migrations.
     */
    public function up(): void
    {
        Schema::create('pets', function (Blueprint $table) {
            $table->id();

            // Usuario que publica la mascota
            $table->foreignId('user_id')
                ->constrained() // referencia a users.id
                ->onDelete('cascade');

            $table->string('name');           // Nombre de la mascota
            $table->unsignedTinyInteger('age'); // 0–255, suficiente para edades 0–30
            $table->string('breed');          // Raza
            $table->string('category');       // Perros, Gatos, Roedores, Otro

            $table->text('description')->nullable(); // Descripción larga

            $table->string('size');           // Pequeño, Mediano, Grande
            $table->string('sex');            // Macho, Hembra
            $table->string('age_category');   // Cachorro, Joven, Adulto

            $table->string('color')->nullable();
            $table->string('location')->nullable();
            $table->string('image_url')->nullable(); // URL de imagen en vez de drawable

            $table->timestamps();
        });
    }


    /**
     * Reverse the migrations.
     */
    public function down(): void
    {
        Schema::dropIfExists('pets');
    }
};
