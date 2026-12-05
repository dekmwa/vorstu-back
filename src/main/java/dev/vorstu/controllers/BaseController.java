package dev.vorstu.controllers;

import dev.vorstu.dto.Student;
import dev.vorstu.repositories.StudentRepository;
import dev.vorstu.services.StudentRepositoryService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.*;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("api/base")
public class BaseController {
    private StudentRepositoryService studentsRepository;

    @Autowired
    public BaseController(StudentRepositoryService repository) {
        this.studentsRepository = repository;
    }

    @GetMapping("students/count")
    public Long getStudentsCount() { return studentsRepository.getStudentsCount(); }

    @GetMapping("students/count-by-filter")
    public Long getStudentsCountBy(@RequestParam(value = "filter") String filter) {
        return studentsRepository.getStudentsCountBy(filter);
    }

    @GetMapping("students")
    public List<Student> getAllStudents() {
        return studentsRepository.getAllStudents();
    }

    @GetMapping("students/paginated")
    public List<Student> getStudentsPaginated(@RequestParam(value = "number") int pageNumber,
                                              @RequestParam(value = "size") int pageSize) {
        return studentsRepository.getAllStudents(pageNumber, pageSize);
    }

    @GetMapping("students/fsp")
    public List<Student> getStudentsFilteredSortedPaginated(@RequestParam(value="pageSize") int pageSize,
                                                            @RequestParam(value="pageNumber") int pageNumber,
                                                            @RequestParam(value="filter") String filter,
                                                            @RequestParam(value="sortCol") String sortCol,
                                                            @RequestParam(value="sortDir") String sortDir) {
        return studentsRepository.getStudentsFilteredSortedPaginated(pageSize, pageNumber, filter, sortCol, sortDir);
    }

    @GetMapping("students/fsppage")
    public Page<Student> getStudentsFilteredSortedPaginatedPage(@RequestParam(value="pageSize") int pageSize,
                                                                @RequestParam(value="pageNumber") int pageNumber,
                                                                @RequestParam(value="filter") String filter,
                                                                @RequestParam(value="sortCol") String sortCol,
                                                                @RequestParam(value="sortDir") String sortDir) {
        return studentsRepository.getStudentsFilteredSortedPaginatedPage(pageSize, pageNumber, filter, sortCol, sortDir);
    }

    @GetMapping("students/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentsRepository.getStudentById(id);
    }

    @GetMapping(value = "students/filter", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Student> getStudentByGroup(@RequestParam(value = "group") String group) {
        return studentsRepository.getStudentsByGroup(group);
    }

    @PostMapping(value = "students", produces = MediaType.APPLICATION_JSON_VALUE)
    public Student createStudent(@RequestBody Student student) {
        studentsRepository.addStudent(student);
        return student;
    }

    @PutMapping(value = "students", produces = MediaType.APPLICATION_JSON_VALUE)
    public Student updateStudent(@RequestBody Student student) {
        studentsRepository.updateStudent(student);
        return student;
    }

    @DeleteMapping(value = "students/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Long deleteStudent(@PathVariable Long id) {
        studentsRepository.deleteStudent(id);
        return id;
    }
}
