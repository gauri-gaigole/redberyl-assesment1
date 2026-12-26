package com.jsp.parking.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jsp.parking.entity.parkingEntity;
@Repository
public interface parkingrepo extends JpaRepository<parkingEntity, Integer>{

}
