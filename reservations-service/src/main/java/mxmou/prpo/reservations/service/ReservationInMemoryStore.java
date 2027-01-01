package mxmou.prpo.reservations.service;

import jakarta.enterprise.context.ApplicationScoped;
import mxmou.prpo.reservations.persistence.ReservationRecord;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
class ReservationInMemoryStore {
    // Stores reservations in memory
    // Database layer will be implemented later
    final Map<String, ReservationRecord> reservations = new ConcurrentHashMap<>();

    public List<ReservationRecord> getAllReservations() {
        return new ArrayList<>(reservations.values());
    }

    public void add(ReservationRecord reservation) {
        reservations.put(reservation.id(), reservation);
    }

    public ReservationRecord get(String id) {
        return reservations.get(id);
    }

    public ReservationRecord update(ReservationRecord reservation) {
        return reservations.replace(reservation.id(), reservation);
    }

    public ReservationRecord remove(String id) {
        return reservations.remove(id);
    }
}
