package dev.vorstu.controllers;

import dev.vorstu.dto.StudentDto;
import dev.vorstu.services.StudentServiceV2;
import dev.vorstu.student.Student;
import dev.vorstu.student.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentControllerV2 {
    private final StudentServiceV2 studentService;

    public StudentControllerV2(StudentServiceV2 studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/groupmates")
    public Page<Student> getGroupmates(@AuthenticationPrincipal Jwt jwt,
                              @RequestParam(defaultValue = "") String filter,
                              @RequestParam(defaultValue = "id") String sortCol,
                              @RequestParam(defaultValue = "asc") String sortDir,
                              @RequestParam(defaultValue = "0") int pageNumber,
                              @RequestParam(defaultValue = "10") int pageSize) {
        return studentService.getGroupmates(jwt, filter, sortCol, sortDir, pageNumber, pageSize);
    }

    

//    @GetMapping
//    public Page<Student> list(Authentication auth,
//                              @RequestParam(defaultValue = "") String filter,
//                              @RequestParam(defaultValue = "id") String sortCol,
//                              @RequestParam(defaultValue = "asc") String sortDir,
//                              @RequestParam(defaultValue = "0") int pageNumber,
//                              @RequestParam(defaultValue = "10") int pageSize) {
//        return studentService.getVisibleStudents(auth, filter, sortCol, sortDir, pageNumber, pageSize);
//    }
//
//    @GetMapping("/{id}")
//    public Student getById(@PathVariable Long id) {
//        return studentService.getById(id);
//    }
//
//    @PutMapping("/{id}")
//    public Student update(@PathVariable Long id,
//                          @RequestBody StudentDto dto,
//                          Authentication auth) {
//        boolean isAdmin = auth.getAuthorities().stream()
//                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
//        return service.update(id, dto, isAdmin);
//    }
//
//    @PreAuthorize("hasRole('ADMIN')")
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id) {
//        service.delete(id);
//    }
}
