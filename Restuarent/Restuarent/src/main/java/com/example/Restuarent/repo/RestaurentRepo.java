package com.example.Restuarent.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Restuarent.entity.Restaurent;
@Repository
public interface RestaurentRepo extends JpaRepository<Restaurent,Integer> {

	


//
//	void deleteAllById(Integer id);

}
