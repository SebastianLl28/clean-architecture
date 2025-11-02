package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author Alonso
 */
@Entity
@Table(name = "grade")
@Data
public class GradeJpaEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "grade_id")
  private Integer gradeId;

  @Column(name = "enrollment_id", nullable = false, insertable = false, updatable = false)
  private Integer enrollmentId;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "enrollment_id", unique = true, nullable = false,
      foreignKey = @ForeignKey(name = "fk_enrollment"))
  private EnrollmentJpaEntity enrollment;

  @Column(precision = 5, scale = 2)
  private BigDecimal score;

  @Column(columnDefinition = "TEXT")
  private String observation;

  @Column(name = "score_set_at")
  private LocalDateTime scoreSetAt;

  @Column(nullable = false)
  private Boolean passed;

  @Column(nullable = false)
  private Boolean finalized;

  @Column(name = "created_at")
  private LocalDateTime createdAt;

  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  public GradeJpaEntity() {
  }

}
