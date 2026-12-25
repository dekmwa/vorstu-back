package dev.vorstu.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.vorstu.entity.GroupProfessor;

import java.util.List;

public interface GroupProfessorRepository extends JpaRepository<GroupProfessor, Long> {

    boolean existsByGroupIdAndProfessorId(Long groupId, Long professorId);

    List<GroupProfessor> findByGroupId(Long groupId);

    List<GroupProfessor> findByProfessorId(Long professorId);

    void deleteByGroupIdAndProfessorId(Long groupId, Long professorId);
}