package com.faifly.demo.repository;

import com.faifly.demo.models.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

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

    @Query("""
        SELECT v FROM Visit v
        JOIN FETCH v.doctor
        WHERE v.patient.id IN :patientIds
        AND v.startDateTime = (
            SELECT MAX(v2.startDateTime)
            FROM Visit v2
            WHERE v2.patient.id = v.patient.id AND v2.doctor.id = v.doctor.id
        )
    """)
    List<Visit> findLatestVisitsByPatientIds(@Param("patientIds") List<Long> patientIds);

    @Query("SELECT v.doctor.id as doctorId, COUNT(DISTINCT v.patient.id) as totalPatients " +
            "FROM Visit v WHERE v.doctor.id IN :doctorIds GROUP BY v.doctor.id")
    List<DoctorPatientCountProjection> countUniquePatientsForDoctors(@Param("doctorIds") Set<Long> doctorIds);
}
