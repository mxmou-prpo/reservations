package mxmou.prpo.reservations.service;

import mxmou.prpo.reservations.persistence.ReservationDao;
import mxmou.prpo.reservations.persistence.ReservationRecord;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {
    @InjectMocks
    ReservationServiceImpl service;

    @Mock
    ReservationDao dao;

    Instant dateFrom = OffsetDateTime.of(2027, 1, 15,
            17, 0, 0, 0, ZoneOffset.UTC).toInstant();

    Instant dateTo = OffsetDateTime.of(2027, 1, 15,
            18, 30, 0, 0, ZoneOffset.UTC).toInstant();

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

        when(dao.getAll()).thenReturn(List.of(reservation1));

        List<ReservationRecord> allReservations = service.getAllReservations();
        assertIterableEquals(List.of(reservation1), allReservations);
    }

    @Test
    void getRoomReservations() {
        ReservationRecord reservation1 = new ReservationRecord(
                "reservation1", "user1", 1, dateFrom, dateTo);

        when(dao.getByRoom(1)).thenReturn(List.of(reservation1));

        List<ReservationRecord> room1Reservations = service.getRoomReservations(1);
        assertIterableEquals(List.of(reservation1), room1Reservations);
    }

    @Test
    void createReservation() {
        ReservationRecord newReservation = service.createReservation(new ReservationRecord(
                null, "user1", 1, dateFrom, dateTo));
        assertNotNull(newReservation);
        assertNotNull(newReservation.id());
        verify(dao).add(newReservation);
    }

    @Test
    void getReservation() {
        ReservationRecord reservation1 = new ReservationRecord(
                "reservation1", "user1", 1, dateFrom, dateTo);
        when(dao.get("reservation1")).thenReturn(Optional.of(reservation1));
        ReservationRecord reservation = service.getReservation("reservation1");
        assertEquals(reservation1, reservation);
    }

    @Test
    void updateReservation() {
        ReservationRecord reservation = new ReservationRecord(
                null, "user1", 1, dateFrom, dateTo);
        when(dao.update(any())).thenAnswer(
                invocation -> Optional.of(invocation.getArgument(0)));
        ReservationRecord newReservation = service.updateReservation(
                "reservation1", reservation);
        assertNotNull(newReservation);
        assertNotNull(newReservation.id());
        verify(dao).update(newReservation);
    }

    @Test
    void deleteReservation() {
        when(dao.remove(any())).thenReturn(true);
        service.deleteReservation("reservation1");
        verify(dao).remove("reservation1");
    }
}
