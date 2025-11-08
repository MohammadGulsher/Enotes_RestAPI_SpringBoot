package com.enotes.Service;

import java.util.List;

import com.enotes.Entity.Category;

public interface CategoryService {

	public Category saveCategory(Category category);
	
	public List<Category> getAllCategory();
	
	public List<Category> getAllCategoryActive();
	
	public Category getByIdCategory(int id) throws Exception;
	
	public Boolean DeleteCategory(int id);
	
	public Category updateCategory(Category category);
}
