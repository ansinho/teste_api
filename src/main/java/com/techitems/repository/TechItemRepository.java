package com.techitems.repository;

import com.techitems.model.TechItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TechItemRepository extends JpaRepository<TechItem, Long> {
    
    List<TechItem> findByCategory(String category);
    
    List<TechItem> findByBrand(String brand);
    
    Optional<TechItem> findByNameIgnoreCase(String name);
    
    List<TechItem> findByQuantityLessThan(Integer quantity);
}
