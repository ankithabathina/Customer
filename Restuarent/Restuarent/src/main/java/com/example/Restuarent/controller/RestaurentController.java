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

import com.example.Restuarent.entity.Restaurent;
import com.example.Restuarent.service.RestaurentService;


	@RestController
	@RequestMapping("/api/v1/restaurents")
	public class RestaurentController{
		
		
		@Autowired
		RestaurentService  service;
		
		//addRestaurant
		@PostMapping()
		public Restaurent addRestaurent(@RequestBody Restaurent restaurent)
		{
			return service.addRestaurent(restaurent);
		}
		
		//getAllRestaurants
		
	      @GetMapping()
		 public List<Restaurent> getAllRestaurent( )
		 {
	    	  return service.getAllRestaurent();
		 }
	      //getRestaurantById
	      @GetMapping("/{id}")
	      public Restaurent getRestaurentById(@PathVariable Integer id)
	      {
	    	  return service.getRestaurentById(id);
	      }
	      
	      //deleteRestaurant
	      @DeleteMapping("/{id}")
	      public String deleteRestaurentById(@PathVariable  Integer id)
	      {
	    	  service.deleteRestaurentById(id);
	    	  return "deleted successfully";
	      }
	      
	      //updateRestaurent
	      @PutMapping("/{id}")
	      public Restaurent updateRestuarent(@PathVariable Integer id,@RequestBody Restaurent restaurent )
	      {
	    	   return service.updateRestuarent(id, restaurent);
	      }

	}



