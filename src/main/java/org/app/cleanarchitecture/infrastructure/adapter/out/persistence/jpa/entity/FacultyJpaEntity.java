package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Alonso
 */
@Entity
@Table(name = "faculty")
@Data
public class FacultyJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "faculty_id")
  private Integer facultyId;

  @Column(unique = true, nullable = false, length = 100)
  private String name;

  @Column(columnDefinition = "TEXT")
  private String description;

  @Column(length = 100)
  private String location;

  @Column(length = 100)
  private String dean;

  @Column(name = "registration_date")
  private LocalDateTime registrationDate;

  @Column(nullable = false)
  private Boolean active;

  @OneToMany(mappedBy = "faculty")
  private List<CareerJpaEntity> careers = new ArrayList<>();

  public FacultyJpaEntity() {
  }

}
