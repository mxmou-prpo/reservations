package mxmou.prpo.reservations.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import mxmou.prpo.reservations.persistence.ReservationDao;
import mxmou.prpo.reservations.persistence.ReservationRecord;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
class ReservationServiceImpl implements ReservationService {
    @Inject
    ReservationDao dao;

    boolean isReservationValid(ReservationRecord reservation) {
        return reservation.dateFrom() != null &&
                reservation.dateTo() != null &&
                reservation.dateFrom().isBefore(reservation.dateTo());
    }

    @Override
    public List<ReservationRecord> getAllReservations() {
        return dao.getAll();
    }

    @Override
    public List<ReservationRecord> getRoomReservations(int room) {
        return dao.getByRoom(room);
    }

    @Override
    public ReservationRecord createReservation(ReservationRecord reservation) {
        if (!isReservationValid(reservation)) {
            throw new InvalidReservationException();
        }
        String id = UUID.randomUUID().toString();
        ReservationRecord newReservation = new ReservationRecord(id, reservation.userId(),
                reservation.room(), reservation.dateFrom(), reservation.dateTo());
        dao.add(newReservation);
        return newReservation;
    }

    @Override
    public ReservationRecord getReservation(String id) {
        return dao.get(id).orElseThrow(() -> new ReservationNotFoundException(id));
    }

    @Override
    public ReservationRecord updateReservation(String id, ReservationRecord reservation) {
        if (!isReservationValid(reservation)) {
            throw new InvalidReservationException();
        }
        ReservationRecord newReservation = new ReservationRecord(id, reservation.userId(),
                reservation.room(), reservation.dateFrom(), reservation.dateTo());
        return dao.update(newReservation).orElseThrow(() -> new ReservationNotFoundException(id));
    }

    @Override
    public void deleteReservation(String id) {
        if (!dao.remove(id)) {
            throw new ReservationNotFoundException(id);
        }
    }
}
