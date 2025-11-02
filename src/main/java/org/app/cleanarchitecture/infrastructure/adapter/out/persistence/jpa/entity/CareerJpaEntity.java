package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.app.cleanarchitecture.domain.model.Course;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Alonso
 */

@Entity
@Table(name = "career", uniqueConstraints = {
    @UniqueConstraint(name = "uk_career_name", columnNames = "name")
})
@Data
public class CareerJpaEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "career_id")
  private Integer careerId;

  @Column(name = "faculty_id", nullable = false)
  private Integer facultyId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "faculty_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_faculty"), insertable = false, updatable = false)
  private FacultyJpaEntity faculty;

  @Column(nullable = false, length = 100)
  private String name;

  @Column(columnDefinition = "TEXT")
  private String description;

  @Column(name = "semester_length", nullable = false)
  private Integer semesterLength;

  @Column(name = "degree_awarded", length = 100)
  private String degreeAwarded;

  @Column(name = "registration_date")
  private LocalDateTime registrationDate;

  @Column(nullable = false)
  private Boolean active;

  @OneToMany(mappedBy = "career")
  private List<CourseJpaEntity> courses;

  public CareerJpaEntity() {
  }
}
