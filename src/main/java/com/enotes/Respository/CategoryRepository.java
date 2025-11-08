package com.enotes.Respository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.enotes.Entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer>{

	//Active Category Query with custom..
	public List<Category> findByIsActiveTrueAndIsDeletedFalse();

	//Delete is Custom Query..
	public Optional<Category> findByIdAndIsDeletedFalse(int id);

	//Exists By Name...
	public Boolean existsByName(String name);
}
