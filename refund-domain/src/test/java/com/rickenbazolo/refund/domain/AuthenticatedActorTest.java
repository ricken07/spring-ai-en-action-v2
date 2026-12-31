package com.rickenbazolo.refund.domain;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;
import org.junit.jupiter.api.Test;

class AuthenticatedActorTest {

  @Test
  void shouldRejectNullSubjectId() {
    assertThrows(NullPointerException.class, () -> new AuthenticatedActor(null, Set.of("c1")));
  }

  @Test
  void shouldRejectEmptySubjectId() {
    assertThrows(IllegalArgumentException.class, () -> new AuthenticatedActor("", Set.of("c1")));
  }

  @Test
  void shouldRejectBlankSubjectId() {
    assertThrows(IllegalArgumentException.class, () -> new AuthenticatedActor("  \t", Set.of("c1")));
    assertThrows(IllegalArgumentException.class, () -> new AuthenticatedActor(" \n", Set.of("c1")));
  }

  @Test
  void shouldAcceptNonBlankSubjectId() {
    assertDoesNotThrow(() -> new AuthenticatedActor("alice", Set.of("c1")));
  }

  @Test
  void shouldKeepCanAccessBehavior() {
    AuthenticatedActor actor = new AuthenticatedActor("alice", Set.of("c1"));
    assertTrue(actor.canAccess("c1"));
    assertFalse(actor.canAccess("c2"));
  }
}
