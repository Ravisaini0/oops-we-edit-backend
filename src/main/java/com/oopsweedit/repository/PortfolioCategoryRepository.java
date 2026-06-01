package com.oopsweedit.repository;

import com.oopsweedit.entity.PortfolioCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PortfolioCategoryRepository extends JpaRepository<PortfolioCategory, Long> {
    List<PortfolioCategory> findByActiveTrueOrderByDisplayOrderAscNameAsc();
    List<PortfolioCategory> findAllByOrderByDisplayOrderAscNameAsc();
    boolean existsByNameIgnoreCase(String name);
    Optional<PortfolioCategory> findByNameIgnoreCase(String name);
}
