// package dev.vorstu.security;

// import dev.vorstu.dto.ProfessorDto;
// import dev.vorstu.dto.StudentDto;
// import dev.vorstu.dto.UserDto;
// import dev.vorstu.group.Group;
// import dev.vorstu.group.GroupRepository;
// import dev.vorstu.professor.Professor;
// import dev.vorstu.repositories.ProfessorRepositoryV2;
// import dev.vorstu.repositories.StudentRepositoryV2;
// import dev.vorstu.student.Student;
// import dev.vorstu.user.AppUser;
// import dev.vorstu.user.AppUserRepository;
// import dev.vorstu.user.Role;
// import jakarta.transaction.Transactional;
// import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/admin")
// @PreAuthorize("hasRole('ADMIN')")
// public class AdminController {

//     private final AppUserRepository userRepo;
//     private final StudentRepositoryV2 studentRepo;
//     private final ProfessorRepositoryV2 professorRepo;
//     private final GroupRepository groupRepo;
//     private final PasswordEncoder passwordEncoder;

//     public AdminController(AppUserRepository userRepo,
//             StudentRepositoryV2 studentRepo,
//             ProfessorRepositoryV2 professorRepo,
//             GroupRepository groupRepo,
//             PasswordEncoder passwordEncoder) {
//         this.userRepo = userRepo;
//         this.studentRepo = studentRepo;
//         this.professorRepo = professorRepo;
//         this.groupRepo = groupRepo;
//         this.passwordEncoder = passwordEncoder;
//     }

//     // @PostMapping("/students")
//     @Transactional
//     public Student createStudent(@RequestBody StudentDto dto) {
//         if (dto.getGroupId() == null) {
//             throw new IllegalArgumentException("Для студента нужен groupId");
//         }
//         AppUser u = createUser(dto, Role.ROLE_STUDENT);
//         Group g = groupRepo.findById(dto.getGroupId())
//                 .orElseThrow(() -> new IllegalArgumentException("Группа не найдена"));
//         return studentRepo.save(new Student(dto.getFio(), g, dto.getPhone(), u));
//     }

//     // @PostMapping("/professors")
//     @Transactional
//     public Professor createProfessor(@RequestBody ProfessorDto dto) {
//         AppUser u = createUser(dto, Role.ROLE_PROFESSOR);
//         Professor p = new Professor();
//         p.setFio(dto.getFio());
//         p.setPhone(dto.getPhone());
//         p.setUser(u);
//         return professorRepo.save(p);
//     }

//     private AppUser createUser(UserDto dto, Role role) {
//         if (dto.getPassword() == null || dto.getPassword().length() < 6) {
//             throw new IllegalArgumentException("Пароль минимум 6 символов");
//         }
//         if (userRepo.existsByUsername(dto.getUsername())) {
//             throw new IllegalArgumentException("Пользователь уже существует");
//         }
//         if (userRepo.existsByEmail(dto.getEmail())) {
//             throw new IllegalArgumentException("Email уже используется");
//         }
//         AppUser u = new AppUser();
//         u.setUsername(dto.getUsername());
//         u.setEmail(dto.getEmail());
//         u.setPassword(passwordEncoder.encode(dto.getPassword()));
//         u.setRole(role);
//         return userRepo.save(u);
//     }
// }