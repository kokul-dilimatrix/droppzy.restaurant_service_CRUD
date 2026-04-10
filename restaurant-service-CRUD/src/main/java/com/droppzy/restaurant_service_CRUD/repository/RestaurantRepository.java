package com.droppzy.restaurant_service_CRUD.repository;

import com.droppzy.restaurant_service_CRUD.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}
