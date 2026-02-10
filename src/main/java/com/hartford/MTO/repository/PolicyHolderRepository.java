package com.hartford.MTO.repository;

import com.hartford.MTO.entity.PolicyHolder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyHolderRepository
        extends JpaRepository<PolicyHolder, Long> {
}

