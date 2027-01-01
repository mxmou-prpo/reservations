package mxmou.prpo.reservations.persistence;

import java.time.Instant;

public record ReservationRecord(
        String id,
        String userId,
        int room,
        Instant dateFrom,
        Instant dateTo) {
}
