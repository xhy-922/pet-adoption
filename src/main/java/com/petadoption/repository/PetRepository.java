package com.petadoption.repository;

import com.petadoption.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PetRepository extends JpaRepository<Pet, Integer> {

    List<Pet> findByIsDeleted(Integer isDeleted);

    List<Pet> findByIsDeletedAndStatus(Integer isDeleted, Integer status);
}