package mxmou.prpo.reservations.api;

import io.vertx.core.http.HttpServerResponse;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import mxmou.prpo.reservations.api.model.Reservation;
import mxmou.prpo.reservations.service.ReservationNotFoundException;
import mxmou.prpo.reservations.service.ReservationRecord;
import mxmou.prpo.reservations.service.ReservationService;

import java.util.List;

public class ReservationResource implements ReservationApi {
    @Inject
    ReservationService service;

    @Context
    HttpServerResponse response;

    @Context
    UriInfo uriInfo;

    static Reservation reservationFromRecord(ReservationRecord record) {
        return new Reservation()
                .id(record.id())
                .userId(record.userId())
                .room(record.room())
                .dateFrom(record.dateFrom())
                .dateTo(record.dateTo());
    }

    static ReservationRecord reservationToRecord(Reservation reservation) {
        return new ReservationRecord(reservation.getId(), reservation.getUserId(),
                reservation.getRoom(), reservation.getDateFrom(), reservation.getDateTo());
    }

    @Override
    public List<Reservation> getAllReservations(Integer room) {
        return service
                .getAllReservations(room)
                .stream()
                .map(ReservationResource::reservationFromRecord)
                .toList();
    }

    @Override
    public Reservation createReservation(@Valid @NotNull Reservation reservation) {
        Reservation newReservation = reservationFromRecord(service.createReservation(
                reservationToRecord(reservation)));
        response.setStatusCode(201);
        response.putHeader("Location",
                uriInfo.getAbsolutePathBuilder().path(newReservation.getId()).build().toString());
        return newReservation;
    }

    @Override
    public Reservation getReservation(String id) {
        try {
            return reservationFromRecord(service.getReservation(id));
        } catch (ReservationNotFoundException e) {
            throw new NotFoundException(e);
        }
    }

    @Override
    public Reservation updateReservation(String id, @Valid @NotNull Reservation reservation) {
        try {
            return reservationFromRecord(service.updateReservation(
                    id, reservationToRecord(reservation)));
        } catch (ReservationNotFoundException e) {
            throw new NotFoundException(e);
        }
    }

    @Override
    public void deleteReservation(String id) {
        try {
            service.deleteReservation(id);
        } catch (ReservationNotFoundException e) {
            throw new NotFoundException(e);
        }
    }
}
