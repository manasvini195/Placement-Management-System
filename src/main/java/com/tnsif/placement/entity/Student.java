package com.tnsif.placement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "college_id")
    private College college;

    private long roll;
    private String qualification;
    private String course;
    private int year;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "certificate_id")
    private Certificate certificate;

    @Column(unique = true, nullable = false)
    private long hallTicketNo;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public College getCollege() { return college; }
    public void setCollege(College college) { this.college = college; }
    public long getRoll() { return roll; }
    public void setRoll(long roll) { this.roll = roll; }
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public Certificate getCertificate() { return certificate; }
    public void setCertificate(Certificate certificate) { this.certificate = certificate; }
    public long getHallTicketNo() { return hallTicketNo; }
    public void setHallTicketNo(long hallTicketNo) { this.hallTicketNo = hallTicketNo; }
}