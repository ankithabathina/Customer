package com.ankitha.app02.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ankitha.app02.model.StudentTable;

@Repository
public interface StudentRepo extends JpaRepository<StudentTable,Integer>
{
	



}
