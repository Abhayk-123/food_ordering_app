package com.foodapp.repository;
import com.foodapp.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    List<Restaurant> findByStatus(RestaurantStatus status);
    Optional<Restaurant> findByOwnerId(Long ownerId);
}
