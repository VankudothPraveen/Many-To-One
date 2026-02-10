package com.hartford.MTO.service;

import com.hartford.MTO.entity.Policy;
import com.hartford.MTO.entity.PolicyHolder;
import com.hartford.MTO.repository.PolicyHolderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyHolderService {

    private final PolicyHolderRepository repository;

    public PolicyHolderService(PolicyHolderRepository repository) {
        this.repository = repository;
    }

    public PolicyHolder savePolicyHolder(PolicyHolder holder) {

        // IMPORTANT: set parent reference in child
        for (Policy policy : holder.getPolicies()) {
            policy.setPolicyHolder(holder);
        }

        return repository.save(holder);
    }

    public List<PolicyHolder> getAllPolicyHolders() {
        return repository.findAll();
    }
}
