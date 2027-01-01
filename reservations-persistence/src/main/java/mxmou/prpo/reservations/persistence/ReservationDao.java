package mxmou.prpo.reservations.persistence;

import java.util.List;
import java.util.Optional;

public interface ReservationDao {
    List<ReservationRecord> getAll();
    List<ReservationRecord> getByRoom(int room);
    void add(ReservationRecord reservation);
    Optional<ReservationRecord> get(String id);
    Optional<ReservationRecord> update(ReservationRecord reservation);
    boolean remove(String id);
}
