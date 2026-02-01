package com.example.Restuarent.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Restuarent.entity.Restaurent;
import com.example.Restuarent.repo.RestaurentRepo;


@Service
public class RestaurentService {
	
	
	@Autowired
	private RestaurentRepo repo;
	
	//addRestaurant
	
	public Restaurent addRestaurent( Restaurent restaurent)
	{
		return repo.save(restaurent);
	}
	
	//getAllRestaurants
	
     
	 public List<Restaurent> getAllRestaurent( )
	 {
    	  return repo.findAll();
	 }
     
      public Restaurent getAllRestaurentById(Integer id)
      {
    	  return repo.findById(id)
                  .orElseThrow(() -> new RuntimeException("Restaurant not found"));
      }
      
     
      public String  deleteRestaurentById(Integer id)
      {
    	  repo.deleteById(id);
    	  return "deleted successfully";
      }
      
      //updateRestaurent
    
      public Restaurent updateRestuarent( Integer id, Restaurent restaurent )
      {
    	  Restaurent existing = getRestaurentById(id);
    	  existing.setName(restaurent.getName());
    	  existing.setAddress(restaurent.getAddress());
    	  existing.setLocation(restaurent.getLocation());
    	  existing.setRating(restaurent.getRating());
    	  
    	  return repo.save(existing);
    	  
      }

	  public Restaurent getRestaurentById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	  }

	
	  

}
