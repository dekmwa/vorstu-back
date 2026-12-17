package dev.vorstu.professor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    Optional<Professor> findByUserUsername(String username);

    @Query("SELECT gp.group.id FROM GroupProfessor gp WHERE gp.professor.id = :profId")
    List<Long> findGroupIdsByProfessorId(@Param("profId") Long profId);

    boolean existsByUserUsername(String username);
}