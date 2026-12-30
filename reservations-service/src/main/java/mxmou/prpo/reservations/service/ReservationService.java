package mxmou.prpo.reservations.service;

import java.util.List;

public interface ReservationService {
    public List<ReservationRecord> getAllReservations(Integer room);
    public ReservationRecord createReservation(ReservationRecord reservation);
    public ReservationRecord getReservation(String id);
    public ReservationRecord updateReservation(String id, ReservationRecord reservation);
    public void deleteReservation(String id);
}
