package com.example.Restuarent.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Restuarent.entity.Food;
import com.example.Restuarent.repo.FoodRepo;



@Service
public class FoodService {
	
	@Autowired
	FoodRepo repo;
	
	//addFood
	
	public Food addFood( Food food)
	{
		return repo.save(food);
	}
	
	public List<Food> getFood()
	{
		return repo.findAll();
	}
	
	public Food getAllFoodById(Integer id)
	{
		return repo.findById(id).orElseThrow(() -> new RuntimeException("Restaurant not found"));
	}
	
	public String deleteById(Integer id)
	{
		repo.deleteById(id);
		return "deleted successfully";
	}
	
	public Food updateFood( Integer id , Food food)
	{
		
		Food existing=getFoodById(id);
		existing.setFoodName(food.getFoodName());
		existing.setPrice(food.getPrice());
		existing.setRestaurentid(food.getRestaurentid());
		
		return repo.save(existing);
		
	}

	public Food getFoodById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

}
