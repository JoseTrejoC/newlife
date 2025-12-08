<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Pet extends Model
{
    use HasFactory;

    protected $fillable = [
        'user_id',
        'name',
        'age',
        'breed',
        'category',
        'description',
        'size',
        'sex',
        'age_category',
        'color',
        'location',
        'image_url',
    ];

    public function user()
    {
        return $this->belongsTo(User::class);
    }
}
