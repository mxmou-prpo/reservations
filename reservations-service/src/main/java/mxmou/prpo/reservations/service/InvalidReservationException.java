package mxmou.prpo.reservations.service;

public class InvalidReservationException extends RuntimeException {
    public InvalidReservationException() {
        super("Invalid reservation");
    }
}
