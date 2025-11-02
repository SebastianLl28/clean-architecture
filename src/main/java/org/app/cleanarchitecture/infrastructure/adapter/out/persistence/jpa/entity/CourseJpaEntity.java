package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Alonso
 */
@Entity
@Table(name = "course")
@Data
public class CourseJpaEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "course_id")
  private Integer courseId;

  @Column(name = "career_id", nullable = false)
  private Integer careerId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "career_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_career"), insertable = false, updatable = false)
  private CareerJpaEntity career;

  @Column(unique = true, nullable = false, length = 20)
  private String code;

  @Column(nullable = false, length = 100)
  private String name;

  @Column(columnDefinition = "TEXT")
  private String description;

  @Column(nullable = false)
  private Integer credits;

  @Column(name = "semester_level", nullable = false)
  private Integer semesterLevel;

  @Column(name = "registration_date")
  private LocalDateTime registrationDate;

  @Column(nullable = false)
  private Boolean active;

  @OneToMany(mappedBy = "course")
  private List<SectionJpaEntity> sections = new ArrayList<>();

  @OneToMany(mappedBy = "course")
  private List<PrerequisiteJpaEntity> prerequisites = new ArrayList<>();

  public CourseJpaEntity() {
  }

}
