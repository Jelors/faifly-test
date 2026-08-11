package com.faifly.demo.repository;

import com.faifly.demo.models.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Long> {

    @Query("SELECT CASE WHEN COUNT(v) > 0 THEN TRUE ELSE FALSE END " +
            "FROM Visit v " +
            "WHERE v.doctor.id = :doctorId " +
            "AND v.startDateTime < :newEnd " +
            "AND v.endDateTime > :newStart")
    boolean existsOverlappingVisit(@Param("doctorId") Long doctorId,
                                   @Param("newStart") LocalDateTime newStart,
                                   @Param("newEnd") LocalDateTime newEnd);
}
