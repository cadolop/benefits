package com.olimpica.benefits.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogOutputRepository extends JpaRepository<LogOutput, Long> { }
