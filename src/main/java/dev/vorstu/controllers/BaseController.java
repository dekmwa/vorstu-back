package dev.vorstu.controllers;

import dev.vorstu.dto.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("api/base")
public class BaseController {
    private Long counter = 0L;
    private Long generateId() { return counter++; }
    private final List<Student> students = new ArrayList<>();

    @PostConstruct
    private void init() {
        students.add(new Student(0L, "student one", "bVM", "+956460"));
        students.add(new Student(1L, "student 2", "bVM241", "+6346346"));
        students.add(new Student(2L, "3 student", "bVM", "+953464360"));
    }

    @PostMapping(value = "students", produces = MediaType.APPLICATION_JSON_VALUE)
    public Student createStudent(@RequestBody Student newStudent) {
        return addStudent(newStudent);
    }

    @GetMapping(value = "students/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Student findStudentById(@PathVariable("id") Long id) {
        return getStudentById(id);
    }

    @GetMapping(value = "students/filter", produces = MediaType.APPLICATION_JSON_VALUE)
    public Student[] findStudentsByGroup(@RequestParam("group") String group) {
        return getStudentsByGroup(group);
    }

    @GetMapping("students")
    public List<Student> getAllStudents() {
        return students;
    }

    @PutMapping(value = "students", produces = MediaType.APPLICATION_JSON_VALUE)
    public Student changeStudent(@RequestBody Student changingStudent) {
        return updateStudent(changingStudent);
    }

    @DeleteMapping(value = "students/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Long deleteStudent(@PathVariable("id") Long id) {
        return removeStudent(id);
    }

    private Student addStudent(Student student) {
        student.setId(generateId());
        students.add(student);
        return student;
    }

    private Student getStudentById(Long id) {
        return students.stream()
                .filter(stud -> stud.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("updateStudent: student with id:"+id+" not found"));
    }

    private Student[] getStudentsByGroup(String group) {
        return students.stream()
                .filter(stud -> stud.getGroup().equals(group))
                .toArray(size -> new Student[size]);
    }

    private Student updateStudent(Student student) {
        if (student.getId() == null) {
            throw new RuntimeException("updateStudent: id cannot be null");
        }

        Student changingStudent = students.stream()
                .filter(stud -> Objects.equals(stud.getId(), student.getId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("updateStudent: student with id:"+student.getId()+" not found"));
        changingStudent.setFio(student.getFio());
        changingStudent.setGroup(student.getGroup());
        changingStudent.setPhoneNumber(student.getPhoneNumber());
        return student;
    }

    private Long removeStudent(Long id) {
        students.removeIf(stud -> stud.getId().equals(id));
        return id;
    }

    @GetMapping("check")
    public String greetJava() {
        return "Hello world " + new Date();
    }
}
