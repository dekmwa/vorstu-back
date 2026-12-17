package dev.vorstu.professor;

import dev.vorstu.group.Group;
import dev.vorstu.group.GroupRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository profRepo;
    private final GroupRepository groupRepo;
    private final GroupProfessorRepository gpRepo;

    public ProfessorService(ProfessorRepository profRepo,
                            GroupRepository groupRepo,
                            GroupProfessorRepository gpRepo) {
        this.profRepo = profRepo;
        this.groupRepo = groupRepo;
        this.gpRepo = gpRepo;
    }

    public List<Professor> getAll() {
        return profRepo.findAll();
    }

    public Professor getById(Long id) {
        return profRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Препод не найден: " + id));
    }

    public Professor update(Long id, String fio, String phone) {
        Professor p = getById(id);
        p.setFio(fio);
        p.setPhone(phone);
        return profRepo.save(p);
    }

    public void delete(Long id) {
        profRepo.delete(getById(id));
    }

    @Transactional
    public GroupProfessor assignToGroup(Long professorId, Long groupId) {
        Professor p = getById(professorId);
        Group g = groupRepo.findById(groupId)
                .orElseThrow(() -> new IllegalArgumentException("Группа не найдена: " + groupId));

        if (gpRepo.existsByGroupIdAndProfessorId(groupId, professorId)) {
            throw new IllegalArgumentException("Препод уже назначен на эту группу");
        }
        return gpRepo.save(new GroupProfessor(g, p));
    }

    @Transactional
    public void unassignFromGroup(Long professorId, Long groupId) {
        if (!gpRepo.existsByGroupIdAndProfessorId(groupId, professorId)) {
            throw new IllegalArgumentException("Препод не назначен на эту группу");
        }
        gpRepo.deleteByGroupIdAndProfessorId(groupId, professorId);
    }

    public List<GroupProfessor> getProfessorGroups(Long professorId) {
        return gpRepo.findByProfessorId(professorId);
    }
}