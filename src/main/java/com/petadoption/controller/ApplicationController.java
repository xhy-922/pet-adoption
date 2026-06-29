package com.petadoption.controller;

import com.petadoption.entity.AdoptionApplication;
import com.petadoption.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    // 4. 提交领养申请（POST /api/applications）
    @PostMapping
    public Map<String, Object> submitApplication(@RequestBody AdoptionApplication application) {
        Map<String, Object> response = new HashMap<>();
        AdoptionApplication result = applicationService.submitApplication(application);
        if (result == null) {
            response.put("success", false);
            response.put("message", "宠物不存在或已被领养");
        } else {
            response.put("success", true);
            response.put("data", result);
            response.put("message", "申请提交成功");
        }
        return response;
    }

    // 5. 查询申请状态（GET /api/applications/{id}）
    @GetMapping("/{id}")
    public AdoptionApplication getApplicationById(@PathVariable Integer id) {
        return applicationService.getApplicationById(id);
    }

    // 6. 根据手机号查询申请（GET /api/applications/phone/{phone}）
    @GetMapping("/phone/{phone}")
    public java.util.List<AdoptionApplication> getApplicationsByPhone(@PathVariable String phone) {
        return applicationService.getApplicationsByPhone(phone);
    }

    // 7. 审核申请（PUT /api/applications/{id}/review）
    @PutMapping("/{id}/review")
    public Map<String, Object> reviewApplication(
            @PathVariable Integer id,
            @RequestParam Integer status,
            @RequestParam Integer reviewerId,
            @RequestParam(required = false) String remark) {

        Map<String, Object> response = new HashMap<>();
        AdoptionApplication result = applicationService.reviewApplication(id, status, reviewerId, remark);
        if (result == null) {
            response.put("success", false);
            response.put("message", "申请不存在");
        } else {
            response.put("success", true);
            response.put("data", result);
            response.put("message", status == 1 ? "审核通过" : "审核拒绝");
        }
        return response;
    }
}