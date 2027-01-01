package mxmou.prpo.reservations.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;

@Entity
@Table(name="reservation")
public class ReservationEntity {
    @Id
    @Column(length=36)
    String id;

    @Column(name="user_id", length=36)
    String userId;

    Integer room;

    @Column(name="date_from")
    @JdbcTypeCode(SqlTypes.TIMESTAMP)
    Instant dateFrom;

    @Column(name="date_to")
    @JdbcTypeCode(SqlTypes.TIMESTAMP)
    Instant dateTo;

    public ReservationEntity() {}

    void update(ReservationRecord record) {
        this.userId = record.userId();
        this.room = record.room();
        this.dateFrom = record.dateFrom();
        this.dateTo = record.dateTo();
    }
}
