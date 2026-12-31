package com.rickenbazolo.refund.domain;

import java.util.Objects;
import java.util.Set;

public record AuthenticatedActor(String subjectId, Set<String> allowedCustomerIds) {
  public AuthenticatedActor {
    Objects.requireNonNull(subjectId, "subjectId");
    if (subjectId.isBlank()) {
      throw new IllegalArgumentException("Blank subjectId");
    }
    allowedCustomerIds = Set.copyOf(allowedCustomerIds);
  }

  public boolean canAccess(String customerId) {
    return allowedCustomerIds.contains(customerId);
  }
}
