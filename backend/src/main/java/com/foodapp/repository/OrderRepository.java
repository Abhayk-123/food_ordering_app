package com.foodapp.repository;
import com.foodapp.model.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
    List<Order> findByRestaurantIdOrderByCreatedAtDesc(Long restaurantId);
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByStatusIn(List<OrderStatus> statuses);
    List<Order> findAllByOrderByCreatedAtDesc();
    List<Order> findTop10ByOrderByCreatedAtDesc();
    Optional<Order> findByRazorpayOrderId(String razorpayOrderId);

    @Query("SELECT COALESCE(SUM(o.totalPrice),0) FROM Order o WHERE o.restaurant.id=:id AND o.status='DELIVERED'")
    double sumTotalRevenue(@Param("id") Long restaurantId);

    @Query("SELECT COALESCE(SUM(o.totalPrice),0) FROM Order o WHERE o.status='DELIVERED'")
    double sumTotalRevenue();
}
