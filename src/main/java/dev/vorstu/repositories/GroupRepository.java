package dev.vorstu.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import dev.vorstu.entity.Group;

import java.util.Optional;

public interface GroupRepository extends JpaRepository<Group, Long> {
    Optional<Group> findByName(String name);
    boolean existsByName(String name);

    @Query("""
        SELECT g FROM Group g
        WHERE (:filter = '' OR LOWER(g.name) LIKE LOWER(CONCAT('%', :filter, '%')))
    """)
    Page<Group> findAllFiltered(@Param("filter") String filter, Pageable pageable);
}