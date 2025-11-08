package com.enotes.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.enotes.Entity.Category;
import com.enotes.Service.CategoryService;
import com.enotes.Validation.Validation;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;
	@Autowired
	private Validation validation;
	
	//Save Category...
	@PostMapping("/saveCategory")
	public ResponseEntity<?> saveCategory( @RequestBody Category category)
	{
		validation.ValidationCategory(category);
		return new ResponseEntity<>(categoryService.saveCategory(category),HttpStatus.OK);
	}
	
	//Display AllCategory...
	@GetMapping("/getAllCategory")
	public ResponseEntity<?> getAllCategory()
	{
		List<Category> allCategory=categoryService.getAllCategory();
		if(CollectionUtils.isEmpty(allCategory))
		{
			return ResponseEntity.noContent().build();
		}else
		{
			return new ResponseEntity<>(allCategory,HttpStatus.OK);
		}
	}
	
	//ActiveCategory...
	@GetMapping("/active-Category")
	public ResponseEntity<?> getActiveCategory()
	{
		List<Category> activeCategory=categoryService.getAllCategoryActive();
		if(CollectionUtils.isEmpty(activeCategory))
		{
			return ResponseEntity.noContent().build();
		}else
		{
			return new ResponseEntity<>(activeCategory,HttpStatus.OK);
		}
	}
	//GetByIdCategory...
	@GetMapping("/{id}")
	public ResponseEntity<?> getByIdCategory(@PathVariable int id) throws Exception
	{
		Category cate=categoryService.getByIdCategory(id);
		if(ObjectUtils.isEmpty(cate))
		{
			return new ResponseEntity<>("Category is not Found with Id="+id,HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(cate,HttpStatus.OK);
	}
	//DeleteCategory...
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCategory(@PathVariable Integer id){
		Boolean cateDelete=categoryService.DeleteCategory(id);
		if(ObjectUtils.isEmpty(cateDelete))
		{
			return new ResponseEntity<>("Category is Delete"+id,HttpStatus.INTERNAL_SERVER_ERROR);
		}else
		{
			return new ResponseEntity<>("category is Delete"+cateDelete,HttpStatus.OK);
		}
	}
	
	//UpdateCategory...
	@PutMapping("/updateCategory")
	public ResponseEntity<?> updatedCategory(@RequestBody Category category)
	{
		Category cate=categoryService.updateCategory(category);
		if(ObjectUtils.isEmpty(cate))
		{
			return new ResponseEntity<>("Category is not Update"+category,HttpStatus.NOT_FOUND);
		}else
		{
			return new ResponseEntity<>("Update is SuccessFully"+cate,HttpStatus.OK);
		}
	}
	
}






