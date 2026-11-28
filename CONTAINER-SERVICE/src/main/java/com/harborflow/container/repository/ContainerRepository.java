package com.harborflow.container.repository;

import com.harborflow.container.entity.Container;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContainerRepository
        extends JpaRepository<Container, Long> {

}