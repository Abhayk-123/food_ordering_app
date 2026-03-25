package com.foodapp.restaurant;
import com.foodapp.model.*;
import com.foodapp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/restaurant")
public class RestaurantPartnerController {
    @Autowired private RestaurantRepository restaurantRepo;
    @Autowired private MenuItemRepository menuRepo;
    @Autowired private OrderRepository orderRepo;
    @Autowired private UserRepository userRepo;

    private Restaurant getMyRestaurant(Authentication auth) {
        User owner = userRepo.findByEmail(auth.getName());
        return restaurantRepo.findByOwnerId(owner.getId())
            .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    @GetMapping("/orders")
    public ResponseEntity<List<Order>> getOrders(Authentication auth) {
        Restaurant r = getMyRestaurant(auth);
        return ResponseEntity.ok(orderRepo.findByRestaurantIdOrderByCreatedAtDesc(r.getId()));
    }

    @PostMapping("/orders/{id}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable Long id, @RequestParam String status, Authentication auth) {
        Order order = orderRepo.findById(id).orElseThrow();
        order.setStatus(OrderStatus.valueOf(status));
        orderRepo.save(order);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/status")
    public ResponseEntity<?> updateOpenStatus(@RequestParam boolean open, Authentication auth) {
        Restaurant r = getMyRestaurant(auth);
        r.setOpen(open);
        restaurantRepo.save(r);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/menu")
    public ResponseEntity<List<MenuItem>> getMenu(Authentication auth) {
        Restaurant r = getMyRestaurant(auth);
        return ResponseEntity.ok(menuRepo.findByRestaurantId(r.getId()));
    }

    @PostMapping("/menu")
    public ResponseEntity<MenuItem> addItem(@RequestBody MenuItem item, Authentication auth) {
        Restaurant r = getMyRestaurant(auth);
        item.setRestaurant(r);
        item.setAvailable(true);
        return ResponseEntity.ok(menuRepo.save(item));
    }

    @PutMapping("/menu/{id}")
    public ResponseEntity<MenuItem> updateItem(@PathVariable Long id, @RequestBody MenuItem updated, Authentication auth) {
        MenuItem item = menuRepo.findById(id).orElseThrow();
        item.setName(updated.getName());
        item.setPrice(updated.getPrice());
        item.setDescription(updated.getDescription());
        item.setCategory(updated.getCategory());
        item.setAvailable(updated.isAvailable());
        return ResponseEntity.ok(menuRepo.save(item));
    }

    @DeleteMapping("/menu/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable Long id, Authentication auth) {
        menuRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/earnings")
    public ResponseEntity<EarningsResponse> getEarnings(Authentication auth) {
        Restaurant r = getMyRestaurant(auth);
        return ResponseEntity.ok(new EarningsResponse(0, 0, 0, orderRepo.sumTotalRevenue(r.getId()), new ArrayList<>()));
    }
}
