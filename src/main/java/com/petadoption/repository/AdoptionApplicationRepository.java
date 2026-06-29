package com.petadoption.repository;

import com.petadoption.entity.AdoptionApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AdoptionApplicationRepository extends JpaRepository<AdoptionApplication, Integer> {

    List<AdoptionApplication> findByPetId(Integer petId);

    List<AdoptionApplication> findByPhone(String phone);

    List<AdoptionApplication> findByIsDeleted(Integer isDeleted);
}