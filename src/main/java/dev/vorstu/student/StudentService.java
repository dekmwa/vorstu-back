// package dev.vorstu.student;

// import dev.vorstu.dto.StudentDto;
// import dev.vorstu.group.Group;
// import dev.vorstu.group.GroupRepository;
// import dev.vorstu.professor.GroupProfessorRepository;
// import dev.vorstu.professor.Professor;
// import dev.vorstu.professor.ProfessorRepository;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.PageRequest;
// import org.springframework.data.domain.Pageable;
// import org.springframework.data.domain.Sort;
// import org.springframework.security.core.Authentication;
// import org.springframework.stereotype.Service;

// import java.util.List;
// import java.util.Set;

// @Service
// public class StudentService {

//     private final StudentRepository repo;
//     private final ProfessorRepository profRepo;
//     private final GroupProfessorRepository gpRepo;
//     private final GroupRepository groupRepo;

//     private static final Set<String> ALLOWED_SORT = Set.of("id", "fio", "phone");

//     public StudentService(StudentRepository repo,
//                           ProfessorRepository profRepo,
//                           GroupProfessorRepository gpRepo,
//                           GroupRepository groupRepo) {
//         this.repo = repo;
//         this.profRepo = profRepo;
//         this.gpRepo = gpRepo;
//         this.groupRepo = groupRepo;
//     }

//     public Page<Student> getVisibleStudents(Authentication auth,
//                                             String filter,
//                                             String sortCol,
//                                             String sortDir,
//                                             int pageNumber,
//                                             int pageSize) {

//         if (!ALLOWED_SORT.contains(sortCol)) sortCol = "id";
//         Sort sort = sortDir.equalsIgnoreCase("desc")
//                 ? Sort.by(sortCol).descending()
//                 : Sort.by(sortCol).ascending();
//         Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

//         String f = filter == null ? "" : filter;

//         if (hasRole(auth, "ROLE_ADMIN")) {
//             return repo.findAllFiltered(f, pageable);
//         }
//         if (hasRole(auth, "ROLE_PROFESSOR")) {
//             Professor prof = profRepo.findByUserUsername(auth.getName())
//                     .orElseThrow(() -> new IllegalArgumentException("Преподаватель не найден"));

//             Long profId = prof.getId();
//             List<Long> groupIds = profRepo.findGroupIdsByProfessorId(profId);

//             if (groupIds.isEmpty()) return Page.empty(pageable);
//             return repo.findByGroupsFiltered(groupIds, f, pageable);
//         }
//         if (hasRole(auth, "ROLE_STUDENT")) {
//             Student me = repo.findByUserUsername(auth.getName())
//                     .orElseThrow(() -> new IllegalArgumentException("Студент не найден"));
//             return repo.findByGroupIdFiltered(me.getGroup().getId(), f, pageable);
//         }
//         return Page.empty(pageable);
//     }

//     public Student getById(Long id) {
//         return repo.findById(id)
//                 .orElseThrow(() -> new IllegalArgumentException("Студент не найден: " + id));
//     }

//     public Student update(Long id, StudentDto req, boolean isAdmin) {
//         Student s = getById(id);
//         s.setFio(req.getFio());
//         s.setPhone(req.getPhone());

//         if (isAdmin && req.getGroupId() != null) {
//             Group g = groupRepo.findById(req.getGroupId())
//                     .orElseThrow(() -> new IllegalArgumentException("Группа не найдена: " + req.getGroupId()));
//             s.setGroup(g);
//         }
//         return repo.save(s);
//     }

//     public void delete(Long id) {
//         repo.delete(getById(id));
//     }

//     private boolean hasRole(Authentication auth, String role) {
//         return auth.getAuthorities().stream()
//                 .anyMatch(a -> a.getAuthority().equals(role));
//     }
// }