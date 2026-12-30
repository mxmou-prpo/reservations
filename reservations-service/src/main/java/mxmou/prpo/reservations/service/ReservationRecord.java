package mxmou.prpo.reservations.service;

import java.time.OffsetDateTime;

public record ReservationRecord(
        String id,
        String userId,
        int room,
        OffsetDateTime dateFrom,
        OffsetDateTime dateTo) {
}
