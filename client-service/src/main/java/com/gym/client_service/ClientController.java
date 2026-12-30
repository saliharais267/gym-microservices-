package com.gym.client_service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final List<Client> clients = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ClientController() {
        // منخرط تجريبي واحد باش كي تفتحي المتصفح تشوفي بيانات مباشرة
        clients.add(new Client(idGenerator.getAndIncrement(), "Saliha Rais", "0550000000", "saliha@gym.dz", true));
    }

    // 1. عرض كل المنخرطين
    @GetMapping
    public List<Client> getAllClients() {
        return clients;
    }

    // 2. عرض منخرط واحد بالرقم التعريفي (هذا اللي راح تستعمله ريما!)
    @GetMapping("/{id}")
    public ResponseEntity<Client> getClientById(@PathVariable Long id) {
        return clients.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. إضافة منخرط جديد
    @PostMapping
    public ResponseEntity<Client> createClient(@RequestBody Client client) {
        client.setId(idGenerator.getAndIncrement());
        client.setActive(true);
        clients.add(client);
        return ResponseEntity.ok(client);
    }

    // 4. حذف منخرط
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteClient(@PathVariable Long id) {
        boolean removed = clients.removeIf(c -> c.getId().equals(id));
        if (removed) {
            return ResponseEntity.ok("تم حذف المنخرط بنجاح.");
        }
        return ResponseEntity.notFound().build();
    }
}