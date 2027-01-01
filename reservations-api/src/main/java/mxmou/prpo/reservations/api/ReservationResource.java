package mxmou.prpo.reservations.api;

import io.vertx.core.http.HttpServerResponse;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import mxmou.prpo.reservations.api.model.Reservation;
import mxmou.prpo.reservations.service.InvalidReservationException;
import mxmou.prpo.reservations.service.ReservationNotFoundException;
import mxmou.prpo.reservations.persistence.ReservationRecord;
import mxmou.prpo.reservations.service.ReservationService;

import java.time.ZoneOffset;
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
                .dateFrom(record.dateFrom().atOffset(ZoneOffset.UTC))
                .dateTo(record.dateTo().atOffset(ZoneOffset.UTC));
    }

    static ReservationRecord reservationToRecord(Reservation reservation) {
        return new ReservationRecord(
                reservation.getId(),
                reservation.getUserId(),
                reservation.getRoom(),
                reservation.getDateFrom().toInstant(),
                reservation.getDateTo().toInstant()
        );
    }

    @Override
    public List<Reservation> getAllReservations(Integer room) {
        List<ReservationRecord> list;
        if (room == null) {
            list = service.getAllReservations();
        } else {
            list = service.getRoomReservations(room);
        }
        return list.stream()
                .map(ReservationResource::reservationFromRecord)
                .toList();
    }

    @Override
    public Reservation createReservation(@Valid @NotNull Reservation reservation) {
        try {
            Reservation newReservation = reservationFromRecord(service.createReservation(
                    reservationToRecord(reservation)));
            response.setStatusCode(201);
            response.putHeader("Location",
                    uriInfo.getAbsolutePathBuilder().path(newReservation.getId()).build().toString());
            return newReservation;
        } catch (InvalidReservationException e) {
            throw new BadRequestException(e);
        }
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
        } catch (InvalidReservationException e) {
            throw new BadRequestException(e);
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
