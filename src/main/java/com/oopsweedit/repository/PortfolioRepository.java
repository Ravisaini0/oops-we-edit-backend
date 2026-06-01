package com.oopsweedit.repository;

import com.oopsweedit.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {
    List<Portfolio> findByActiveTrueOrderByCreatedAtDesc();
    List<Portfolio> findByCategoryAndActiveTrueOrderByCreatedAtDesc(String category);
    long countByActiveTrue();
}
