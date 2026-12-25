// package dev.vorstu.professor;

// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.query.Param;

// import java.util.List;
// import java.util.Optional;

// public interface ProfessorRepository extends JpaRepository<Professor, Long> {

//     Optional<Professor> findByUserUsername(String username);

//     @Query("SELECT gp.group.id FROM GroupProfessor gp WHERE gp.professor.id = :profId")
//     List<Long> findGroupIdsByProfessorId(@Param("profId") Long profId);

//     @Query("""
//         SELECT p FROM Professor p
//         WHERE (:filter = '' 
//             OR LOWER(p.fio) LIKE LOWER(CONCAT('%', :filter, '%'))
//             OR LOWER(p.phone) LIKE LOWER(CONCAT('%', :filter, '%'))
//             OR LOWER(p.user.username) LIKE LOWER(CONCAT('%', :filter, '%'))
//             OR LOWER(p.user.email) LIKE LOWER(CONCAT('%', :filter, '%')))
//     """)
//     Page<Professor> findAllFiltered(@Param("filter") String filter, Pageable pageable);

//     boolean existsByUserUsername(String username);
// }