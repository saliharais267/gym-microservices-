package com.gym.client_service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final List<Client> clients = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @GetMapping
    public ResponseEntity<List<Client>> getAllClients() {
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Client> getClientById(@PathVariable Long id) {
        return clients.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Client> createClient(@RequestBody Client client) {
        client.setId(idGenerator.getAndIncrement());
        client.setActive(true);
        clients.add(client);
        return ResponseEntity.ok(client);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteClient(@PathVariable Long id) {
        boolean removed = clients.removeIf(c -> c.getId().equals(id));
        if (removed) {
            return ResponseEntity.ok("تم حذف المنخرط بنجاح.");
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}/subscriptions")
    public ResponseEntity<String> getClientSubscriptions(@PathVariable Long id) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = "http://localhost:8082/subscriptions";
            String response = restTemplate.getForObject(url, String.class);
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            return ResponseEntity.status(502)
                    .body("تعذر الوصول إلى subscription-service: " + ex.getMessage());
        }
    }
}