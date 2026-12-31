package com.rickenbazolo.refund.domain;

import java.util.Objects;
import java.util.Set;

public record AuthenticatedActor(String subjectId, Set<String> allowedCustomerIds) {
  public AuthenticatedActor {
    Objects.requireNonNull(subjectId);
    if (subjectId.isBlank()) {
      throw new IllegalArgumentException("Blank identifier");
    }
    allowedCustomerIds = Set.copyOf(allowedCustomerIds);
  }

  public boolean canAccess(String customerId) {
    return allowedCustomerIds.contains(customerId);
  }
}
