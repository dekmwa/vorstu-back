package dev.vorstu.repositories;

import dev.vorstu.entity.AppUser;
import dev.vorstu.entity.Student;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepositoryV2 extends JpaRepository<Student, Long> {
    @Query("""
    SELECT s FROM Student s
    WHERE s.group.id = :groupId
      AND (:filter = ''
           OR LOWER(s.fio) LIKE LOWER(CONCAT('%', :filter, '%'))
           OR LOWER(s.phone) LIKE LOWER(CONCAT('%', :filter, '%'))
           OR CAST(s.id AS string) LIKE CONCAT('%', :filter, '%'))
    """)
    Page<Student> getGroupmates(@Param("filter") String filter,
                                @Param("groupId") Long groupId,
                                Pageable pageable);

    @Query("""
            SELECT s FROM Student s
              WHERE (:filter = ''
                   OR LOWER(s.fio) LIKE LOWER(CONCAT('%', :filter, '%'))
                   OR LOWER(s.phone) LIKE LOWER(CONCAT('%', :filter, '%'))
                   OR CAST(s.id AS string) LIKE CONCAT('%', :filter, '%'))
            """)
    Page<Student> getStudents(@Param("filter") String filter,
                            Pageable pageable);

    @Query("SELECT s.group FROM Student s WHERE s.id = :student_id")
    Long getGroupIdByStudentId(@Param("student_id") Long studentId);

    Student findByUserUsername(String username);

    Student getByUser(AppUser user);

    @Query("""
        SELECT s FROM Student s
        WHERE s.group.id IN :groupIds
          AND (:filter = ''
               OR LOWER(s.fio) LIKE LOWER(CONCAT('%', :filter, '%'))
               OR LOWER(s.phone) LIKE LOWER(CONCAT('%', :filter, '%'))
               OR CAST(s.id AS string) LIKE CONCAT('%', :filter, '%'))
        """)
    Page<Student> findByGroupsFiltered(@Param("groupIds") List<Long> groupIds,
        @Param("filter") String filter,
        Pageable pageable);

    @Query("""
        SELECT s FROM Student s
        WHERE s.id = :studId
        AND s.group.id IN :groupIds
    """)
    Optional<Student> findByStudentIdInProfessorGroups(@Param("studId") Long studId,
                                            @Param("groupIds") List<Long> groupIds);
}
