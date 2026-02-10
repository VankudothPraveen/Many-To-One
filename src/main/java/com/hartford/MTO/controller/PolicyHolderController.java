package com.hartford.MTO.controller;

import com.hartford.MTO.entity.PolicyHolder;
import com.hartford.MTO.service.PolicyHolderService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/policyholders")
public class PolicyHolderController {

    private final PolicyHolderService service;

    public PolicyHolderController(PolicyHolderService service) {
        this.service = service;
    }

    @PostMapping
    public PolicyHolder createPolicyHolder(
            @RequestBody PolicyHolder holder) {
        return service.savePolicyHolder(holder);
    }

    @GetMapping
    public List<PolicyHolder> getAllPolicyHolders() {
        return service.getAllPolicyHolders();
    }
}

