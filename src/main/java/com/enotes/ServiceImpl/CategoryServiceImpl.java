package com.enotes.ServiceImpl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.spel.ast.OpAnd;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.enotes.Entity.Category;
import com.enotes.Exception.ExistDataException;
import com.enotes.Exception.ResourceNotFoundException;
import com.enotes.Respository.CategoryRepository;
import com.enotes.Service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{

	@Autowired
	private CategoryRepository categoryRepository;
	
	
	@Override
	public Category saveCategory(Category category) {
		category.setIsDeleted(false);
		category.setCreatedBy(1);
		category.setCreatedOn(new Date());
		Boolean exist=categoryRepository.existsByName(category.getName());
		if(exist)
		{
			throw new ExistDataException("Category is Already exist");
		}
		return categoryRepository.save(category);
	}

	@Override
	public List<Category> getAllCategory() {
		return categoryRepository.findAll();
	}

	@Override
	public List<Category> getAllCategoryActive() {
		List<Category> categories=categoryRepository.findByIsActiveTrueAndIsDeletedFalse();
		return categories;
	}

	@Override
	public Category getByIdCategory(int id) throws Exception {
		Category findById=categoryRepository.findByIdAndIsDeletedFalse(id)
			.orElseThrow(()-> new ResourceNotFoundException("category is not found with id="+id));
		if(!ObjectUtils.isEmpty(findById))
		{
			if(findById.getName()==null)
			{
				throw new IllegalArgumentException("Name is null");
			}
			return findById;
		}
		return null;
	}

	@Override
	public Boolean DeleteCategory(int id) {
		Optional<Category> deleteCategory=categoryRepository.findById(id);
		if(deleteCategory.isPresent())
		{
			Category cate=deleteCategory.get();
			cate.setIsDeleted(true);
			categoryRepository.save(cate);
			return true;
		}
		return false;
	}

	@Override
	public Category updateCategory(Category category) {
		Optional<Category> cate=categoryRepository.findById(category.getId());
		if(cate.isPresent())
		{
			Category categories=cate.get();
			category.setCreatedBy(categories.getCreatedBy());
			category.setCreatedOn(categories.getCreatedOn());
			category.setIsDeleted(categories.getIsDeleted());
			
			category.setUpdatedBy(1);
			category.setUpdatedDate(new Date());
			 
			return categoryRepository.save(category);
			 
		}
		return category;
	}


}
