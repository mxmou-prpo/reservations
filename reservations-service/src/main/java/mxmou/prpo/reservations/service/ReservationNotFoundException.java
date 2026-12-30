package mxmou.prpo.reservations.service;

public class ReservationNotFoundException extends RuntimeException {
    public ReservationNotFoundException(String id) {
        super("Unknown reservation: " + id);
    }
}
