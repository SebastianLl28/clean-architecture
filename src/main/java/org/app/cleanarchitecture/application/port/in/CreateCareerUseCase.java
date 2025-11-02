package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.command.CreateCareerCommand;
import org.app.cleanarchitecture.application.dto.response.CareerResponse;

/**
 * @author Alonso
 */
public interface CreateCareerUseCase {

  CareerResponse createCareer(CreateCareerCommand createCareerCommand);

}
