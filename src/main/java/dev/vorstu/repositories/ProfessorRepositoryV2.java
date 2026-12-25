package dev.vorstu.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import dev.vorstu.professor.Professor;
import dev.vorstu.student.Student;
import dev.vorstu.user.AppUser;

import java.util.List;

public interface ProfessorRepositoryV2 extends JpaRepository<Professor, Long> {

    Professor findByUserUsername(String username);

    @Query("SELECT gp.group.id FROM GroupProfessor gp WHERE gp.professor.id = :profId")
    List<Long> findGroupIdsByProfessorId(@Param("profId") Long profId);

    @Query("""
                SELECT p FROM Professor p
                WHERE (:filter = ''
                    OR LOWER(p.fio) LIKE LOWER(CONCAT('%', :filter, '%'))
                    OR LOWER(p.phone) LIKE LOWER(CONCAT('%', :filter, '%'))
                    OR LOWER(p.user.username) LIKE LOWER(CONCAT('%', :filter, '%'))
                    OR LOWER(p.user.email) LIKE LOWER(CONCAT('%', :filter, '%')))
            """)
    Page<Professor> findAllFiltered(@Param("filter") String filter, Pageable pageable);

    boolean existsByUserUsername(String username);

    Professor getByUser(AppUser user);
}