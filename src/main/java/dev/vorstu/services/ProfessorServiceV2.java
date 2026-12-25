package dev.vorstu.services;

import dev.vorstu.entity.Group;
import dev.vorstu.entity.GroupProfessor;
import dev.vorstu.entity.Professor;
import dev.vorstu.repositories.GroupProfessorRepository;
import dev.vorstu.repositories.GroupRepository;
import dev.vorstu.repositories.ProfessorRepositoryV2;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class ProfessorServiceV2 {

    private final ProfessorRepositoryV2 professorRepository;
    private final GroupRepository groupRepository;
    private final GroupProfessorRepository groupProfessorRepository;

    private static final Set<String> ALLOWED_SORT = Set.of("id", "fio", "phone");

    public ProfessorServiceV2(ProfessorRepositoryV2 profRepo,
            GroupRepository groupRepo,
            GroupProfessorRepository gpRepo) {
        this.professorRepository = profRepo;
        this.groupRepository = groupRepo;
        this.groupProfessorRepository = gpRepo;
    }

    public List<Professor> getAll() {
        return professorRepository.findAll();
    }

    public Page<Professor> getAllFiltered(String filter,
            String sortCol,
            String sortDir,
            int pageNumber,
            int pageSize) {
        if (!ALLOWED_SORT.contains(sortCol))
            sortCol = "id";
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortCol).descending()
                : Sort.by(sortCol).ascending();
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        String f = filter == null ? "" : filter;
        return professorRepository.findAllFiltered(f, pageable);
    }

    public Professor getById(Long id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Препод не найден: " + id));
    }

    public Professor update(Long id, String fio, String phone) {
        Professor p = getById(id);
        p.setFio(fio);
        p.setPhone(phone);
        return professorRepository.save(p);
    }

    public void delete(Long id) {
        professorRepository.delete(getById(id));
    }

    // public GroupProfessor assignToGroup(Long professorId, Long groupId) {
    //     Professor p = getById(professorId);
    //     Group g = groupRepository.findById(groupId)
    //             .orElseThrow(() -> new IllegalArgumentException("Группа не найдена: " + groupId));

    //     if (groupProfessorRepository.existsByGroupIdAndProfessorId(groupId, professorId)) {
    //         throw new IllegalArgumentException("Препод уже назначен на эту группу");
    //     }
    //     return groupProfessorRepository.save(new GroupProfessor(g, p));
    // }

    // public void unassignFromGroup(Long professorId, Long groupId) {
    //     if (!groupProfessorRepository.existsByGroupIdAndProfessorId(groupId, professorId)) {
    //         throw new IllegalArgumentException("Препод не назначен на эту группу");
    //     }
    //     groupProfessorRepository.deleteByGroupIdAndProfessorId(groupId, professorId);
    // }

    // public List<GroupProfessor> getProfessorGroups(Long professorId) {
    //     return groupProfessorRepository.findByProfessorId(professorId);
    // }
}