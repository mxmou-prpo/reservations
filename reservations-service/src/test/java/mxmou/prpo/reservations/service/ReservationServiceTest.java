package mxmou.prpo.reservations.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {
    @InjectMocks
    ReservationServiceImpl service;

    @Mock
    ReservationInMemoryStore store;

    OffsetDateTime dateFrom = OffsetDateTime.of(2027, 1, 15,
            17, 0, 0, 0, ZoneOffset.UTC);

    OffsetDateTime dateTo = OffsetDateTime.of(2027, 1, 15,
            18, 30, 0, 0, ZoneOffset.UTC);

    @Test
    void isReservationValid() {
        ReservationRecord validReservation = new ReservationRecord(
                "reservation1", "user1", 1, dateFrom, dateTo);
        ReservationRecord invalidReservation = new ReservationRecord(
                "reservation2", "user2", 2, dateTo, dateFrom);

        assertTrue(service.isReservationValid(validReservation));
        assertFalse(service.isReservationValid(invalidReservation));
    }

    @Test
    void getAllReservations() {
        ReservationRecord reservation1 = new ReservationRecord(
                "reservation1", "user1", 1, dateFrom, dateTo);
        ReservationRecord reservation2 = new ReservationRecord(
                "reservation2", "user2", 2, dateFrom, dateTo);

        when(store.getAllReservations()).thenReturn(List.of(reservation1, reservation2));

        List<ReservationRecord> allReservations = service.getAllReservations(null);
        assertIterableEquals(List.of(reservation1, reservation2), allReservations);

        List<ReservationRecord> room1Reservations = service.getAllReservations(1);
        assertIterableEquals(List.of(reservation1), room1Reservations);
    }

    @Test
    void createReservation() {
        ReservationRecord newReservation = service.createReservation(new ReservationRecord(
                null, "user1", 1, dateFrom, dateTo));
        assertNotNull(newReservation);
        assertNotNull(newReservation.id());
        verify(store).add(newReservation);
    }

    @Test
    void getReservation() {
        ReservationRecord reservation1 = new ReservationRecord(
                "reservation1", "user1", 1, dateFrom, dateTo);
        when(store.get("reservation1")).thenReturn(reservation1);
        ReservationRecord reservation = service.getReservation("reservation1");
        assertEquals(reservation1, reservation);
    }

    @Test
    void updateReservation() {
        ReservationRecord reservation = new ReservationRecord(
                null, "user1", 1, dateFrom, dateTo);
        when(store.update(any())).thenReturn(reservation);
        ReservationRecord newReservation = service.updateReservation(
                "reservation1", reservation);
        assertNotNull(newReservation);
        assertNotNull(newReservation.id());
        verify(store).update(newReservation);
    }

    @Test
    void deleteReservation() {
        when(store.remove(any())).thenReturn(new ReservationRecord(
                "reservation1", "user1", 1, dateFrom, dateTo));
        service.deleteReservation("reservation1");
        verify(store).remove("reservation1");
    }
}
