package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Alonso
 */
@Entity
@Table(name = "teacher")
@Data
public class TeacherJpaEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "teacher_id")
  private Integer teacherId;

  @Column(nullable = false, length = 50)
  private String name;

  @Column(name = "last_name", nullable = false, length = 50)
  private String lastName;

  @Column(name = "document_number", unique = true, nullable = false, length = 20)
  private String documentNumber;

  @Column(unique = true, nullable = false, length = 100)
  private String email;

  @Column(name = "phone_number", length = 20)
  private String phoneNumber;

  @Column(length = 100)
  private String specialty;

  @Column(name = "academic_degree", length = 100)
  private String academicDegree;

  @Column(name = "registration_date")
  private LocalDateTime registrationDate;

  @Column(nullable = false)
  private Boolean active;

  @OneToMany(mappedBy = "teacher")
  private List<SectionJpaEntity> sections;

  public TeacherJpaEntity() {
  }
}
