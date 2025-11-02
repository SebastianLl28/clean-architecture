package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.app.cleanarchitecture.domain.model.valueobjects.EnrollmentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author Alonso
 */
@Entity
@Table(name = "enrollment", uniqueConstraints = {
    @UniqueConstraint(name = "uk_enrollment", columnNames = {"student_id", "section_id"})
})
@Data
public class EnrollmentJpaEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "enrollment_id")
  private Integer enrollmentId;

  @Column(name = "student_id", nullable = false, insertable = false, updatable = false)
  private Integer studentId;

  @Column(name = "section_id", nullable = false, insertable = false, updatable = false)
  private Integer sectionId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "student_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_student"))
  private StudentJpaEntity student;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "section_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_section"))
  private SectionJpaEntity section;

  @Column(name = "enrolled_at")
  private LocalDateTime enrolledAt;

  @Column(name = "cancelled_at")
  private LocalDateTime cancelledAt;

  @Column(name = "completed_at")
  private LocalDateTime completedAt;

  @Column(nullable = false, precision = 10, scale = 2)
  private BigDecimal cost;

  @Column(name = "paid_total", precision = 10, scale = 2)
  private BigDecimal paidTotal;

  @Column(name = "last_payment_reference", length = 100)
  private String lastPaymentReference;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private EnrollmentStatus status;

  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  @OneToOne(mappedBy = "enrollment")
  private GradeJpaEntity grade;

  public EnrollmentJpaEntity() {
  }

}
