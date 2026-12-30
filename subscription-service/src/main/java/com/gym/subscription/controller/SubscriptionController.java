package com.gym.subscription.controller;

import com.gym.subscription.model.Subscription;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private final List<Subscription> subscriptions = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(3);

    public SubscriptionController() {
        subscriptions.add(new Subscription(1L, 1L, "Monthly", 3000.0, "ACTIVE"));
        subscriptions.add(new Subscription(2L, 2L, "Yearly", 28000.0, "ACTIVE"));
    }

    @GetMapping
    public List<Subscription> getAll() {
        return subscriptions;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subscription> getById(@PathVariable Long id) {
        return subscriptions.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Subscription create(@RequestBody Subscription subscription) {
        subscription.setId(idCounter.getAndIncrement());
        if (subscription.getStatus() == null || subscription.getStatus().isBlank()) {
            subscription.setStatus("ACTIVE");
        }
        subscriptions.add(subscription);
        return subscription;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Subscription> update(@PathVariable Long id, @RequestBody Subscription updated) {
        for (Subscription s : subscriptions) {
            if (s.getId().equals(id)) {
                s.setClientId(updated.getClientId());
                s.setPlanName(updated.getPlanName());
                s.setPrice(updated.getPrice());
                s.setStatus(updated.getStatus());
                return ResponseEntity.ok(s);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = subscriptions.removeIf(s -> s.getId().equals(id));
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}