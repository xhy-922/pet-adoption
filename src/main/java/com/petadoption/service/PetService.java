package com.petadoption.service;

import com.petadoption.entity.Pet;
import com.petadoption.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    // 获取所有未被删除的宠物
    public List<Pet> getAllPets() {
        return petRepository.findByIsDeleted(0);
    }

    // 获取所有未被删除且待领养的宠物
    public List<Pet> getAvailablePets() {
        return petRepository.findByIsDeletedAndStatus(0, 0);
    }

    // 根据ID获取宠物详情
    public Pet getPetById(Integer id) {
        return petRepository.findById(id).orElse(null);
    }
}