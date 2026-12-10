
package ch.zli.m223.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.AssertTrue;

public class EntryDto {

  @NotNull(message = "Check-In ist erforderlich")
  private LocalDateTime checkIn;

  @NotNull(message = "Check-Out ist erforderlich")
  private LocalDateTime checkOut;

  public LocalDateTime getCheckIn() {
    return checkIn;
  }

  public void setCheckIn(LocalDateTime checkIn) {
    this.checkIn = checkIn;
  }

  public LocalDateTime getCheckOut() {
    return checkOut;
  }

  public void setCheckOut(LocalDateTime checkOut) {
    this.checkOut = checkOut;
  }

  @AssertTrue(message = "Check-In muss vor Check-Out liegen")
  public boolean isCheckInBeforeCheckOut() {
    if (checkIn == null || checkOut == null) {
      return true;
    }

    return checkIn.isBefore(checkOut);
  }
}
