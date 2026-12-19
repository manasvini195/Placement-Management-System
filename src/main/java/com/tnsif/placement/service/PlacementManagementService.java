package com.tnsif.placement.service;

import com.tnsif.placement.entity.*;
import com.tnsif.placement.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlacementManagementService {

    private final UserRepository userRepo;
    private final CollegeRepository collegeRepo;
    private final CertificateRepository certRepo;
    private final StudentRepository studentRepo;
    private final PlacementRepository placementRepo;

    public PlacementManagementService(
            UserRepository userRepo,
            CollegeRepository collegeRepo,
            CertificateRepository certRepo,
            StudentRepository studentRepo,
            PlacementRepository placementRepo) {
        this.userRepo = userRepo;
        this.collegeRepo = collegeRepo;
        this.certRepo = certRepo;
        this.studentRepo = studentRepo;
        this.placementRepo = placementRepo;
    }

    public User addUser(User user) { return userRepo.save(user); }

    public User login(String name, String password) {
        return userRepo.findByName(name)
                .filter(u -> u.getPassword().equals(password))
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));
    }

    public College addCollege(College college) { return collegeRepo.save(college); }
    public List<College> getColleges() { return collegeRepo.findAll(); }

    public Student addStudent(Student student) {
        if (studentRepo.findByHallTicketNo(student.getHallTicketNo()).isPresent()) {
            throw new IllegalStateException("Hall ticket already registered");
        }
        return studentRepo.save(student);
    }

    public Student searchByHallTicket(long hallTicketNo) {
        return studentRepo.findByHallTicketNo(hallTicketNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
    }

    public List<Student> searchByName(String name) {
        return studentRepo.findByNameContainingIgnoreCase(name);
    }

    public Certificate verifyCertificate(String code) {
        Certificate cert = certRepo.findByCertificateCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Certificate not found"));
        cert.setVerified(true);
        return certRepo.save(cert);
    }

    public Placement addPlacement(Placement placement) { return placementRepo.save(placement); }
    public List<Placement> getPlacements() { return placementRepo.findAll(); }
    public void cancelPlacement(Long id) { placementRepo.deleteById(id); }
}
