package com.gym.coach_service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/coaches")
public class CoachController {

    private final List<Coach> coaches = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @GetMapping
    public List<Coach> getAllCoaches() {
        return coaches;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coach> getCoachById(@PathVariable Long id) {
        return coaches.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Coach> createCoach(@RequestBody Coach coach) {
        coach.setId(idGenerator.getAndIncrement());
        coaches.add(coach);
        return ResponseEntity.ok(coach);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCoach(@PathVariable Long id) {
        boolean removed = coaches.removeIf(c -> c.getId().equals(id));
        if (removed) {
            return ResponseEntity.ok("تم حذف المدرب بنجاح.");
        }
        return ResponseEntity.notFound().build();
    }
}