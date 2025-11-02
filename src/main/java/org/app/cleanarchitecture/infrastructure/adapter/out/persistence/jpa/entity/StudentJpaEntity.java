package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Alonso
 */
@Entity
@Table(name = "student")
@Data
public class StudentJpaEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "student_id")
  private Integer studentId;

  @Column(name = "document_number", unique = true, nullable = false, length = 20)
  private String documentNumber;

  @Column(nullable = false, length = 50)
  private String name;

  @Column(name = "last_name", nullable = false, length = 50)
  private String lastName;

  @Column(unique = true, nullable = false, length = 100)
  private String email;

  @Column(name = "phone_number", length = 20)
  private String phoneNumber;

  @Column(name = "date_of_birth", nullable = false)
  private LocalDate dateOfBirth;

  @Column(length = 200)
  private String address;

  @Column(name = "created_at")
  private LocalDateTime createdAt;

  @Column(nullable = false)
  private Boolean active;

  @OneToMany(mappedBy = "student")
  private List<EnrollmentJpaEntity> enrollments = new ArrayList<>();

  public StudentJpaEntity() {
  }

}
