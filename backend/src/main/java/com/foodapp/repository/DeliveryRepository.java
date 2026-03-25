package com.foodapp.repository;
import com.foodapp.model.DeliveryBoy;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DeliveryRepository extends JpaRepository<DeliveryBoy, Long> {
    DeliveryBoy findByEmail(String email);
    DeliveryBoy findByCurrentOrderId(Long orderId);
}
