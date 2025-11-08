package com.enotes.Validation;

import java.util.LinkedHashMap;
import java.util.Map;

import org.hibernate.annotations.Comment;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import com.enotes.Entity.Category;
import com.enotes.Exception.ValidationException;

@Component
public class Validation {
	
	
	public void ValidationCategory(Category category)
	{
		Map<String,Object> error=new LinkedHashMap<>();
		
		if(ObjectUtils.isEmpty(category))
		{
			throw new IllegalArgumentException("category object JSON/should not be null");
		}
		
		//	Validation Name in Project
			if(ObjectUtils.isEmpty(category.getName()))
			{
				error.put("name","name is not empty");
			}else
			{
				if(category.getName().length() <10)
					
				{
					error.put("name","name is Lenght min 10");
				}if(category.getName().length()>100)
				{
					error.put("name","name is lenght max 100");
				}
			}
		
			//Validation Description Project with apply...
			if(ObjectUtils.isEmpty(category.getDescription()))
			{
				error.put("Description","Description is not khali");
			}
			else
			{
				if(category.getDescription().length() <10)
				{
					error.put("descrpition","Description is lenght min 10");
				}
				if(category.getDescription().length()>100 )
				{
					error.put("Descrpition","Descrpiton max lenght 100");
				}
			}
			if(!error.isEmpty())
			{
				throw new ValidationException(error);
			}
		}
			
}
