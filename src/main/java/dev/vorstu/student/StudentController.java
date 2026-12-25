// package dev.vorstu.student;

// import dev.vorstu.dto.StudentDto;
// import org.springframework.data.domain.Page;
// import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.security.core.Authentication;
// import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/students")
// public class StudentController {

//     private final StudentService service;

//     public StudentController(StudentService service) {
//         this.service = service;
//     }

//     @GetMapping
//     public Page<Student> list(Authentication auth,
//                               @RequestParam(defaultValue = "") String filter,
//                               @RequestParam(defaultValue = "id") String sortCol,
//                               @RequestParam(defaultValue = "asc") String sortDir,
//                               @RequestParam(defaultValue = "0") int pageNumber,
//                               @RequestParam(defaultValue = "10") int pageSize) {
//         return service.getVisibleStudents(auth, filter, sortCol, sortDir, pageNumber, pageSize);
//     }

//     @PreAuthorize("hasRole('ADMIN') " +
//             "or (hasRole('PROFESSOR') and @studentSecurity.isInProfessorGroup(#id, authentication.name)) " +
//             "or (hasRole('STUDENT') and (@studentSecurity.isSelf(#id, authentication.name) " +
//             "or @studentSecurity.isInStudentGroup(#id, authentication.name)))")
//     @GetMapping("/{id}")
//     public Student getById(@PathVariable Long id) {
//         return service.getById(id);
//     }

//     @PreAuthorize("hasRole('ADMIN') " +
//             "or (hasRole('PROFESSOR') and @studentSecurity.isInProfessorGroup(#id, authentication.name)) " +
//             "or (hasRole('STUDENT') and @studentSecurity.isSelf(#id, authentication.name))")
//     @PutMapping("/{id}")
//     public Student update(@PathVariable Long id,
//                           @RequestBody StudentDto dto,
//                           Authentication auth) {
//         boolean isAdmin = auth.getAuthorities().stream()
//                 .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
//         return service.update(id, dto, isAdmin);
//     }

//     @PreAuthorize("hasRole('ADMIN')")
//     @DeleteMapping("/{id}")
//     public void delete(@PathVariable Long id) {
//         service.delete(id);
//     }
// }