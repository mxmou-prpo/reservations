package mxmou.prpo.reservations.persistence;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class JpaReservationDao implements ReservationDao {
    @Inject
    ReservationRepository repository;

    @Override
    @Transactional
    public List<ReservationRecord> getAll() {
        return repository.findAll()
                .stream()
                .map(JpaReservationDao::entityToRecord)
                .toList();
    }

    @Override
    @Transactional
    public List<ReservationRecord> getByRoom(int room) {
        return repository.find("where room=?1", room)
                .stream()
                .map(JpaReservationDao::entityToRecord)
                .toList();
    }

    @Override
    @Transactional
    public void add(ReservationRecord reservation) {
        repository.persist(entityFromRecord(reservation));
    }

    @Override
    @Transactional
    public Optional<ReservationRecord> get(String id) {
        ReservationEntity entity = repository.findById(id);
        if (entity == null) {
            return Optional.empty();
        }
        return Optional.of(entityToRecord(entity));
    }

    @Override
    @Transactional
    public Optional<ReservationRecord> update(ReservationRecord reservation) {
        ReservationEntity entity = repository.findById(reservation.id());
        if (entity == null) {
            return Optional.empty();
        }
        entity.update(reservation);
        return Optional.of(entityToRecord(entity));
    }

    @Override
    @Transactional
    public boolean remove(String id) {
        return repository.deleteById(id);
    }

    public static ReservationEntity entityFromRecord(ReservationRecord record) {
        ReservationEntity entity = new ReservationEntity();
        entity.id = record.id();
        entity.update(record);
        return entity;
    }

    public static ReservationRecord entityToRecord(ReservationEntity entity) {
        return new ReservationRecord(
                entity.id,
                entity.userId,
                entity.room,
                entity.dateFrom,
                entity.dateTo
        );
    }
}
