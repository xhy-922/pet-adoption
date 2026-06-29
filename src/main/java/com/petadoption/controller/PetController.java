package com.petadoption.controller;

import com.petadoption.entity.Pet;
import com.petadoption.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    @Autowired
    private PetService petService;

    // 1. 获取所有宠物列表（GET /api/pets）
    @GetMapping
    public List<Pet> getAllPets() {
        return petService.getAllPets();
    }

    // 2. 获取所有待领养宠物（GET /api/pets/available）
    @GetMapping("/available")
    public List<Pet> getAvailablePets() {
        return petService.getAvailablePets();
    }

    // 3. 获取宠物详情（GET /api/pets/{id}）
    @GetMapping("/{id}")
    public Pet getPetById(@PathVariable Integer id) {
        return petService.getPetById(id);
    }
}