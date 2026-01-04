package com.abc.Springdatarest.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.abc.Springdatarest.Model.Cars;

@Repository
public interface CarsRepository extends JpaRepository<Cars, Integer> {
}