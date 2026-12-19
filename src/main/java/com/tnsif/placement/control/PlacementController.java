package com.tnsif.placement.control;

import com.tnsif.placement.entity.*;
import com.tnsif.placement.service.PlacementManagementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PlacementController {

    private final PlacementManagementService service;

    public PlacementController(PlacementManagementService service) {
        this.service = service;
    }

    @PostMapping("/users")
    public User registerUser(@RequestBody User user) { return service.addUser(user); }

    @PostMapping("/auth/login")
    public ResponseEntity<User> login(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(service.login(body.get("name"), body.get("password")));
    }

    @PostMapping("/colleges")
    public College addCollege(@RequestBody College college) { return service.addCollege(college); }

    @GetMapping("/colleges")
    public List<College> getColleges() { return service.getColleges(); }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) { return service.addStudent(student); }

    @GetMapping("/students/hall-ticket/{no}")
    public Student byHallTicket(@PathVariable long no) { return service.searchByHallTicket(no); }

    @GetMapping("/students/search")
    public List<Student> byName(@RequestParam String name) { return service.searchByName(name); }

    @PostMapping("/certificates/verify/{code}")
    public Certificate verifyCertificate(@PathVariable String code) { return service.verifyCertificate(code); }

    @PostMapping("/placements")
    public Placement schedulePlacement(@RequestBody Placement placement) { return service.addPlacement(placement); }

    @GetMapping("/placements")
    public List<Placement> getPlacements() { return service.getPlacements(); }

    @DeleteMapping("/placements/{id}")
    public ResponseEntity<Void> cancelPlacement(@PathVariable Long id) {
        service.cancelPlacement(id);
        return ResponseEntity.noContent().build();
    }
}