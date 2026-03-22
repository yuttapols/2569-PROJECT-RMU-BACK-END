package com.it.reservation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.it.reservation.entities.StudentEntities;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntities, Long>{
    
    public List<StudentEntities> findByFirstName(String firstName);

    @Query("SELECT s FROM StudentEntities s WHERE s.lastName = ?1")
    public List<StudentEntities> getLastName(String lastName);

    @Query("SELECT s FROM StudentEntities s WHERE s.firstName LIKE %?1%")
    public List<StudentEntities> searchByFirstName(String firstName);
}
