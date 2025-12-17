package com.export.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExporterRespository extends JpaRepository<ExporterDate,Integer> {

}
