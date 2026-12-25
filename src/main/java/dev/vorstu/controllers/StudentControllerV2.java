package dev.vorstu.controllers;

import dev.vorstu.dto.StudentDto;
import dev.vorstu.services.StudentServiceV2;
import dev.vorstu.student.Student;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/students")
public class StudentControllerV2 {
    private final StudentServiceV2 studentService;

    public StudentControllerV2(StudentServiceV2 studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/by-student-group")
    public Page<Student> getByStudentGroup(
                            @AuthenticationPrincipal Jwt jwt,
                            @RequestParam(name = "filter", defaultValue = "") String filter,
                            @RequestParam(name = "sortCol", defaultValue = "id") String sortCol,
                            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir,
                            @RequestParam(name = "pageNumber", defaultValue = "0") int pageNumber,
                            @RequestParam(name = "pageSize", defaultValue = "10") int pageSize) {
        return studentService.getGroupmates(jwt, filter, sortCol, sortDir, pageNumber, pageSize);
    }

    @GetMapping("/by-professor-groups")
    public Page<Student> getByProfessorGroups(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(name = "filter", defaultValue = "") String filter,
            @RequestParam(name = "sortCol", defaultValue = "id") String sortCol,
            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir,
            @RequestParam(name = "pageNumber", defaultValue = "0") int pageNumber,
            @RequestParam(name = "pageSize", defaultValue = "10") int pageSize) {
        return studentService.getByProfessorGroups(jwt, filter, sortCol, sortDir, pageNumber, pageSize);
    }

   @GetMapping("/all")
   public Page<Student> getAll(
                            @AuthenticationPrincipal Jwt jwt,
                            @RequestParam(name = "filter", defaultValue = "") String filter,
                            @RequestParam(name = "sortCol", defaultValue = "id") String sortCol,
                            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir,
                            @RequestParam(name = "pageNumber", defaultValue = "0") int pageNumber,
                            @RequestParam(name = "pageSize", defaultValue = "10") int pageSize) {
       return studentService.getStudents(jwt, filter, sortCol, sortDir, pageNumber, pageSize);
   }

   @GetMapping("/{id}")
   public Student getById(@PathVariable(name = "id") Long id) {
       return studentService.getById(id);
   }

   @PutMapping("/{id}")
   public Student update(@PathVariable(name = "id") Long id,
                         @RequestBody StudentDto dto,
                         Authentication auth) {
       return studentService.update(id, dto);
   }

   @DeleteMapping("/{id}")
   public void delete(@PathVariable(name = "id") Long id) {
       studentService.delete(id);
   }
}
