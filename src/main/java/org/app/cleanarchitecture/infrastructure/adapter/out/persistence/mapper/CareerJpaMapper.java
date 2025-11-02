package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.mapper;

import org.app.cleanarchitecture.domain.model.Career;
import org.app.cleanarchitecture.domain.model.valueobjects.CareerID;
import org.app.cleanarchitecture.domain.model.valueobjects.DegreeTitle;
import org.app.cleanarchitecture.domain.model.valueobjects.FacultyID;
import org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity.CareerJpaEntity;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.ZoneOffset;

/**
 * @author Alonso
 */
@Component
public class CareerJpaMapper {

  public Career toDomainCareer(CareerJpaEntity careerJpaEntity) {
    CareerID careerID = new CareerID(careerJpaEntity.getCareerId());
    FacultyID facultyID = new FacultyID(careerJpaEntity.getFacultyId());
    DegreeTitle degreeTitle = new DegreeTitle(careerJpaEntity.getDegreeAwarded());
    Instant registrationDate = careerJpaEntity.getRegistrationDate().toInstant(ZoneOffset.UTC);

    return Career.rehydrate(careerID, facultyID, careerJpaEntity.getName(),
        careerJpaEntity.getDescription(), careerJpaEntity.getSemesterLength(),
        degreeTitle, registrationDate, careerJpaEntity.getActive());
  }

  public CareerJpaEntity toJpaEntity(Career career) {
    CareerJpaEntity careerJpaEntity = new CareerJpaEntity();

    if (career.getId() != null) {
      careerJpaEntity.setCareerId(career.getId().getValue());
    }

    careerJpaEntity.setFacultyId(career.getFacultyId().getValue());
    careerJpaEntity.setName(career.getName());
    careerJpaEntity.setDescription(career.getDescription());
    careerJpaEntity.setSemesterLength(career.getSemesterLength());
    careerJpaEntity.setDegreeAwarded(career.getDegreeAwarded().getValue());
    careerJpaEntity.setRegistrationDate(Timestamp.from(career.getRegistrationDate()).toLocalDateTime());
    careerJpaEntity.setActive(career.isActive());

    return careerJpaEntity;
  }
}
