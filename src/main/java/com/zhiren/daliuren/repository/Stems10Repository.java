package com.zhiren.daliuren.repository;

import com.zhiren.daliuren.domain.Stems10;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Stems10 entity.
 */
@SuppressWarnings("unused")
@Repository
public interface Stems10Repository extends JpaRepository<Stems10, Long> {}
