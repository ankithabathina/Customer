package com.example.Restuarent.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Restuarent.entity.Food;
import com.example.Restuarent.service.FoodService;

@RestController
@RequestMapping("/api/v1/foods")
public class FoodController {
	@Autowired
	FoodService service;
	
	@PostMapping
	public Food addfood(@RequestBody Food food)
	{
		return service.addFood(food);
	}
	@GetMapping
	public List<Food> getFood()
	{
		return service.getFood();
	}
	@GetMapping("/{id}")
	public Food  getFoodById(@PathVariable Integer id)
	{
		return service.getFoodById(id);
	}
	@DeleteMapping("/{id}")
	public String deleteFood(@PathVariable Integer id)
	{
		service.deleteById(id);
		return "deleted successfully";
	}
	@PutMapping("/{id}")
	
		public Food updateFood(@PathVariable Integer id,@RequestBody Food food)
		{
			return service.updateFood(id, food);
		}
	}
	


