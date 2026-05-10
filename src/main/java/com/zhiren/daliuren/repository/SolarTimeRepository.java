package com.zhiren.daliuren.repository;

import com.zhiren.daliuren.domain.SolarTime;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SolarTime entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SolarTimeRepository extends JpaRepository<SolarTime, String> {}
