package dev.vorstu.services;

import dev.vorstu.entity.Group;
import dev.vorstu.entity.GroupProfessor;
import dev.vorstu.entity.Professor;
import dev.vorstu.repositories.GroupProfessorRepository;
import dev.vorstu.repositories.GroupRepository;
import dev.vorstu.repositories.ProfessorRepositoryV2;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GroupProfessorService {

    private final GroupProfessorRepository gpRepo;
    private final ProfessorRepositoryV2 professorRepo;
    private final GroupRepository groupRepo;

    public GroupProfessorService(GroupProfessorRepository gpRepo,
            ProfessorRepositoryV2 professorRepo,
            GroupRepository groupRepo) {
        this.gpRepo = gpRepo;
        this.professorRepo = professorRepo;
        this.groupRepo = groupRepo;
    }

    @Transactional
    public GroupProfessor assignToGroup(Long professorId, Long groupId) {
        Professor p = professorRepo.findById(professorId)
                .orElseThrow(() -> new IllegalArgumentException("Преподаватель не найден: " + professorId));
        Group g = groupRepo.findById(groupId)
                .orElseThrow(() -> new IllegalArgumentException("Группа не найдена: " + groupId));

        if (gpRepo.existsByGroupIdAndProfessorId(groupId, professorId)) {
            throw new IllegalArgumentException("Преподаватель уже назначен на эту группу");
        }
        return gpRepo.save(new GroupProfessor(g, p));
    }

    @Transactional
    public void unassignFromGroup(Long professorId, Long groupId) {
        if (!gpRepo.existsByGroupIdAndProfessorId(groupId, professorId)) {
            throw new IllegalArgumentException("Преподаватель не назначен на эту группу");
        }
        gpRepo.deleteByGroupIdAndProfessorId(groupId, professorId);
    }

    public List<GroupProfessor> getProfessorGroups(Long professorId) {
        return gpRepo.findByProfessorId(professorId);
    }
}