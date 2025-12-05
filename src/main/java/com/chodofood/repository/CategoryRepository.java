package com.chodofood.repository;

import com.chodofood.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByIsActiveTrue();
    
    @Query("SELECT c, COUNT(p) as productCount FROM Category c " +
           "LEFT JOIN Product p ON c.id = p.category.id AND p.isAvailable = true " +
           "WHERE c.isActive = true " +
           "GROUP BY c.id")
    List<Object[]> findAllWithProductCount();
}