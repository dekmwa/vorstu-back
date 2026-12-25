package dev.vorstu.user;

import dev.vorstu.dto.*;
import dev.vorstu.group.Group;
import dev.vorstu.group.GroupRepository;
import dev.vorstu.professor.Professor;
import dev.vorstu.repositories.ProfessorRepositoryV2;
import dev.vorstu.repositories.StudentRepositoryV2;
import dev.vorstu.security.JwtService;
import dev.vorstu.student.Student;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AppUserRepository userRepo;
    private final GroupRepository groupRepo;
    private final StudentRepositoryV2 studentRepo;
    private final ProfessorRepositoryV2 professorRepo;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthController(AppUserRepository userRepo,
                          GroupRepository groupRepo,
                          StudentRepositoryV2 studentRepo,
                          ProfessorRepositoryV2 professorRepo,
                          JwtService jwtService,
                          PasswordEncoder passwordEncoder,
                          AuthenticationManager authenticationManager) {
        this.userRepo = userRepo;
        this.groupRepo = groupRepo;
        this.studentRepo = studentRepo;
        this.professorRepo = professorRepo;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/sign-up/student")
    @Transactional
    public JwtAuthenticationResponse signUpStudent(@RequestBody StudentDto dto) {
        if (dto.getGroupId() == null) {
            throw new IllegalArgumentException("Для студента нужен groupId");
        }
        AppUser u = createUser(dto, Role.ROLE_STUDENT);
        Group g = groupRepo.findById(dto.getGroupId())
                .orElseThrow(() -> new IllegalArgumentException("Группа не найдена"));
        Student savedStudent = studentRepo.save(new Student(dto.getFio(), g, dto.getPhone(), u));
        return new JwtAuthenticationResponse(jwtService.generateToken(u));
    }

    @PostMapping("/sign-up/professor")
    @Transactional
    public JwtAuthenticationResponse signUpProfessor(@RequestBody ProfessorDto dto) {
        AppUser u = createUser(dto, Role.ROLE_PROFESSOR);
        Professor p = new Professor();
        p.setFio(dto.getFio());
        p.setPhone(dto.getPhone());
        p.setUser(u);
        Professor savedProfessor = professorRepo.save(p);
        return new JwtAuthenticationResponse(jwtService.generateToken(u));
    }

    @PostMapping("/sign-up/admin")
    @Transactional
    public JwtAuthenticationResponse signUpAdmin(@RequestBody UserDto dto) {
        AppUser u = createUser(dto, Role.ROLE_ADMIN);
        return new JwtAuthenticationResponse(jwtService.generateToken(u));
    }

    private AppUser createUser(UserDto dto, Role role) {
        if (dto.getPassword() == null || dto.getPassword().length() < 6) {
            throw new IllegalArgumentException("Пароль минимум 6 символов");
        }
        if (userRepo.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("Пользователь уже существует");
        }
        if (userRepo.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email уже используется");
        }
        AppUser u = new AppUser();
        u.setUsername(dto.getUsername());
        u.setEmail(dto.getEmail());
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        u.setRole(role);   // роль ставится В КОДЕ, не из dto
        return userRepo.save(u);
    }

    @PostMapping("/sign-in")
    public JwtAuthenticationResponse signIn(@RequestBody SignInRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );
        AppUser u = userRepo.findByUsername(req.getUsername()).orElseThrow();

        return new JwtAuthenticationResponse(jwtService.generateToken(u));
    }

    @GetMapping("/me")
    public MeResponse me(Authentication auth) {
        AppUser u = userRepo.findByUsername(auth.getName()).orElseThrow();
        return new MeResponse(u.getId(), u.getUsername(), u.getEmail(), u.getRole().name());
    }
}