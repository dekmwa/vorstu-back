// package dev.vorstu.professor;

// import dev.vorstu.group.Group;
// import dev.vorstu.group.GroupRepository;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.PageRequest;
// import org.springframework.data.domain.Pageable;
// import org.springframework.data.domain.Sort;
// import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;

// import java.util.List;
// import java.util.Set;

// @Service
// public class ProfessorService {

//     private final ProfessorRepository profRepo;
//     private final GroupRepository groupRepo;
//     private final GroupProfessorRepository gpRepo;

//     private static final Set<String> ALLOWED_SORT = Set.of("id", "fio", "phone");

//     public ProfessorService(ProfessorRepository profRepo,
//                             GroupRepository groupRepo,
//                             GroupProfessorRepository gpRepo) {
//         this.profRepo = profRepo;
//         this.groupRepo = groupRepo;
//         this.gpRepo = gpRepo;
//     }

//     public List<Professor> getAll() {
//         return profRepo.findAll();
//     }

//     public Page<Professor> getAllFiltered(String filter,
//                                           String sortCol,
//                                           String sortDir,
//                                           int pageNumber,
//                                           int pageSize) {
//         if (!ALLOWED_SORT.contains(sortCol)) sortCol = "id";
//         Sort sort = sortDir.equalsIgnoreCase("desc")
//                 ? Sort.by(sortCol).descending()
//                 : Sort.by(sortCol).ascending();
//         Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
//         String f = filter == null ? "" : filter;
//         return profRepo.findAllFiltered(f, pageable);
//     }

//     public Professor getById(Long id) {
//         return profRepo.findById(id)
//                 .orElseThrow(() -> new IllegalArgumentException("Препод не найден: " + id));
//     }

//     public Professor update(Long id, String fio, String phone) {
//         Professor p = getById(id);
//         p.setFio(fio);
//         p.setPhone(phone);
//         return profRepo.save(p);
//     }

//     public void delete(Long id) {
//         profRepo.delete(getById(id));
//     }

//     @Transactional
//     public GroupProfessor assignToGroup(Long professorId, Long groupId) {
//         Professor p = getById(professorId);
//         Group g = groupRepo.findById(groupId)
//                 .orElseThrow(() -> new IllegalArgumentException("Группа не найдена: " + groupId));

//         if (gpRepo.existsByGroupIdAndProfessorId(groupId, professorId)) {
//             throw new IllegalArgumentException("Препод уже назначен на эту группу");
//         }
//         return gpRepo.save(new GroupProfessor(g, p));
//     }

//     @Transactional
//     public void unassignFromGroup(Long professorId, Long groupId) {
//         if (!gpRepo.existsByGroupIdAndProfessorId(groupId, professorId)) {
//             throw new IllegalArgumentException("Препод не назначен на эту группу");
//         }
//         gpRepo.deleteByGroupIdAndProfessorId(groupId, professorId);
//     }

//     public List<GroupProfessor> getProfessorGroups(Long professorId) {
//         return gpRepo.findByProfessorId(professorId);
//     }
// }