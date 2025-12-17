package com.staff_ms.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrverTimeRepository  extends JpaRepository<OrverTime,Integer> {
}
