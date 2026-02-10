package com.hartford.MTO.repository;

import com.hartford.MTO.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository
        extends JpaRepository<Policy, Long> {
}
