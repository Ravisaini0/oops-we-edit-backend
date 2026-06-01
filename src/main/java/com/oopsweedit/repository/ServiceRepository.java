package com.oopsweedit.repository;

import com.oopsweedit.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceRepository extends JpaRepository<Service, Long> {
    List<Service> findByActiveTrueOrderByDisplayOrderAsc();
}
