package com.rickenbazolo.refund.domain;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Set;
import org.junit.jupiter.api.Test;

class AuthenticatedActorTest {

  @Test
  void shouldRejectNullSubjectId() {
    assertThrows(NullPointerException.class, () -> new AuthenticatedActor(null, Set.of()));
  }

  @Test
  void shouldRejectEmptySubjectId() {
    assertThrows(IllegalArgumentException.class, () -> new AuthenticatedActor("", Set.of()));
  }

  @Test
  void shouldRejectBlankSubjectId() {
    assertThrows(IllegalArgumentException.class, () -> new AuthenticatedActor("  \t", Set.of()));
  }

  @Test
  void shouldAcceptNonBlankSubjectId() {
    assertDoesNotThrow(() -> new AuthenticatedActor("alice", Set.of("alice")));
  }
}
