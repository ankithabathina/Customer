package com.example.Restuarent.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Restuarent.entity.Food;

public interface FoodRepo  extends JpaRepository<Food,Integer>{

}
