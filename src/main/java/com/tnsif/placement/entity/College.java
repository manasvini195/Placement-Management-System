package com.tnsif.placement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "colleges")
public class College {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "college_admin_id")
    private User collegeAdmin;

    @Column(nullable = false)
    private String collegeName;

    private String location;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getCollegeAdmin() { return collegeAdmin; }
    public void setCollegeAdmin(User collegeAdmin) { this.collegeAdmin = collegeAdmin; }
    public String getCollegeName() { return collegeName; }
    public void setCollegeName(String collegeName) { this.collegeName = collegeName; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
