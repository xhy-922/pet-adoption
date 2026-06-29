package com.petadoption.service;

import com.petadoption.entity.AdoptionApplication;
import com.petadoption.entity.Pet;
import com.petadoption.repository.AdoptionApplicationRepository;
import com.petadoption.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private AdoptionApplicationRepository applicationRepository;

    @Autowired
    private PetRepository petRepository;

    // 提交领养申请
    public AdoptionApplication submitApplication(AdoptionApplication application) {
        // 检查宠物是否存在且未被领养
        Pet pet = petRepository.findById(application.getPetId()).orElse(null);
        if (pet == null || pet.getStatus() == 1) {
            return null;  // 宠物不存在或已被领养
        }
        application.setStatus(0);  // 待审核
        application.setCreateTime(LocalDateTime.now());
        application.setIsDeleted(0);
        return applicationRepository.save(application);
    }

    // 根据ID查询申请状态
    public AdoptionApplication getApplicationById(Integer id) {
        return applicationRepository.findById(id).orElse(null);
    }

    // 根据手机号查询所有申请
    public List<AdoptionApplication> getApplicationsByPhone(String phone) {
        return applicationRepository.findByPhone(phone);
    }

    // 审核申请（通过/拒绝）
    public AdoptionApplication reviewApplication(Integer id, Integer status, Integer reviewerId, String remark) {
        AdoptionApplication application = applicationRepository.findById(id).orElse(null);
        if (application == null) {
            return null;
        }
        application.setStatus(status);
        application.setReviewerId(reviewerId);
        application.setReviewTime(LocalDateTime.now());
        application.setReviewRemark(remark);
        application.setUpdatedTime(LocalDateTime.now());

        // 如果审核通过，更新宠物状态为已领养
        if (status == 1) {
            Pet pet = petRepository.findById(application.getPetId()).orElse(null);
            if (pet != null) {
                pet.setStatus(1);
                petRepository.save(pet);
            }
        }
        return applicationRepository.save(application);
    }
}