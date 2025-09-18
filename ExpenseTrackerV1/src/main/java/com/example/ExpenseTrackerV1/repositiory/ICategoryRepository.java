package com.example.ExpenseTrackerV1.repositiory;

import com.example.ExpenseTrackerV1.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICategoryRepository extends JpaRepository<Category,Long> {

    List<Category> findByUserId(Long userId);
}
