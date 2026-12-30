package mxmou.prpo.reservations.service;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class ReservationServiceImpl implements ReservationService {
    // Stores reservations in memory
    // Database layer will be implemented later
    final Map<String, ReservationRecord> reservations = new ConcurrentHashMap<>();

    @Override
    public List<ReservationRecord> getAllReservations(Integer room) {
        ArrayList<ReservationRecord> results = new ArrayList<>();
        for (ReservationRecord reservation : reservations.values()) {
            if (room == null || room.equals(reservation.room())) {
                results.add(reservation);
            }
        }
        return results;
    }

    @Override
    public ReservationRecord createReservation(ReservationRecord reservation) {
        String id = UUID.randomUUID().toString();
        ReservationRecord newReservation = new ReservationRecord(id, reservation.userId(),
                reservation.room(), reservation.dateFrom(), reservation.dateTo());
        reservations.put(id, newReservation);
        return newReservation;
    }

    @Override
    public ReservationRecord getReservation(String id) {
        ReservationRecord reservation = reservations.get(id);
        if (reservation == null) {
            throw new ReservationNotFoundException(id);
        }
        return reservation;
    }

    @Override
    public ReservationRecord updateReservation(String id, ReservationRecord reservation) {
        ReservationRecord newReservation = new ReservationRecord(id, reservation.userId(),
                reservation.room(), reservation.dateFrom(), reservation.dateTo());
        if (reservations.replace(id, newReservation) == null) {
            throw new ReservationNotFoundException(id);
        }
        return newReservation;
    }

    @Override
    public void deleteReservation(String id) {
        if (reservations.remove(id) == null) {
            throw new ReservationNotFoundException(id);
        }
    }
}
