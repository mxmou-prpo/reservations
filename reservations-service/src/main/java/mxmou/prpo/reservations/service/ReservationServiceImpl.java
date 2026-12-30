package mxmou.prpo.reservations.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
class ReservationServiceImpl implements ReservationService {
    @Inject
    ReservationInMemoryStore store;

    @Override
    public List<ReservationRecord> getAllReservations(Integer room) {
        return store.getAllReservations()
                .stream()
                .filter(reservation -> room == null || room.equals(reservation.room()))
                .toList();
    }

    @Override
    public ReservationRecord createReservation(ReservationRecord reservation) {
        String id = UUID.randomUUID().toString();
        ReservationRecord newReservation = new ReservationRecord(id, reservation.userId(),
                reservation.room(), reservation.dateFrom(), reservation.dateTo());
        store.add(newReservation);
        return newReservation;
    }

    @Override
    public ReservationRecord getReservation(String id) {
        ReservationRecord reservation = store.get(id);
        if (reservation == null) {
            throw new ReservationNotFoundException(id);
        }
        return reservation;
    }

    @Override
    public ReservationRecord updateReservation(String id, ReservationRecord reservation) {
        ReservationRecord newReservation = new ReservationRecord(id, reservation.userId(),
                reservation.room(), reservation.dateFrom(), reservation.dateTo());
        if (store.update(newReservation) == null) {
            throw new ReservationNotFoundException(id);
        }
        return newReservation;
    }

    @Override
    public void deleteReservation(String id) {
        if (store.remove(id) == null) {
            throw new ReservationNotFoundException(id);
        }
    }
}
