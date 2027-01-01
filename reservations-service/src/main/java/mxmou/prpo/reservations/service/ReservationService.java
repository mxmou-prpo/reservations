package mxmou.prpo.reservations.service;

import mxmou.prpo.reservations.persistence.ReservationRecord;

import java.util.List;

public interface ReservationService {
    public List<ReservationRecord> getAllReservations();
    public List<ReservationRecord> getRoomReservations(int room);
    public ReservationRecord createReservation(ReservationRecord reservation);
    public ReservationRecord getReservation(String id);
    public ReservationRecord updateReservation(String id, ReservationRecord reservation);
    public void deleteReservation(String id);
}
