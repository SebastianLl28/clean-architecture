package org.app.cleanarchitecture.domain.model.event;

import java.time.Instant;

public interface DomainEvent {
  String aggregateType();
  String aggregateId();
  String eventType();
  Instant occurredOn();
  int version();
}
