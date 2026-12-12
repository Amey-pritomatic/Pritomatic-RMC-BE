package com.company.pritomatic.rmc.repository;

import com.company.pritomatic.rmc.entity.StandardRate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StandardRateRepository extends JpaRepository<StandardRate, Long> {

    StandardRate findTopByOrderByUpdatedDateDesc();
}
