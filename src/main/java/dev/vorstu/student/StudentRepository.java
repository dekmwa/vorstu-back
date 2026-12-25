// package dev.vorstu.student;

// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.query.Param;

// import java.util.List;
// import java.util.Optional;

// public interface StudentRepository extends JpaRepository<Student, Long> {

//     Optional<Student> findByUserUsername(String username);

//     boolean existsByUserUsername(String username);

//     List<Student> findByGroupId(Long groupId);

//     @Query("SELECT s FROM Student s WHERE " +
//             "(:filter = '' OR LOWER(s.fio) LIKE LOWER(CONCAT('%', :filter, '%')) " +
//             "  OR LOWER(s.phone) LIKE LOWER(CONCAT('%', :filter, '%')) " +
//             "  OR CAST(s.id AS string) LIKE CONCAT('%', :filter, '%'))")
//     Page<Student> findAllFiltered(@Param("filter") String filter, Pageable pageable);

//     @Query("SELECT s FROM Student s WHERE s.group.id IN :groupIds AND " +
//             "(:filter = '' OR LOWER(s.fio) LIKE LOWER(CONCAT('%', :filter, '%')) " +
//             "  OR LOWER(s.phone) LIKE LOWER(CONCAT('%', :filter, '%')) " +
//             "  OR CAST(s.id AS string) LIKE CONCAT('%', :filter, '%'))")
//     Page<Student> findByGroupsFiltered(@Param("groupIds") List<Long> groupIds,
//                                        @Param("filter") String filter,
//                                        Pageable pageable);

//     @Query("SELECT s FROM Student s WHERE s.group.id = :groupId AND " +
//             "(:filter = '' OR LOWER(s.fio) LIKE LOWER(CONCAT('%', :filter, '%')) " +
//             "  OR LOWER(s.phone) LIKE LOWER(CONCAT('%', :filter, '%')) " +
//             "  OR CAST(s.id AS string) LIKE CONCAT('%', :filter, '%'))")
//     Page<Student> findByGroupIdFiltered(@Param("groupId") Long groupId,
//                                         @Param("filter") String filter,
//                                         Pageable pageable);
// }