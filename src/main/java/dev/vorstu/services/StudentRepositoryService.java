package dev.vorstu.services;

import dev.vorstu.dto.Student;
import dev.vorstu.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

class StudentIdComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return s1.getId().compareTo(s2.getId());
    }
}

class StudentFIOComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return s1.getFio().toLowerCase().compareTo(s2.getFio().toLowerCase());
    }
}

class StudentGroupComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return s1.getGroup().toLowerCase().compareTo(s2.getGroup().toLowerCase());
    }
}

class StudentPhoneComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return s1.getPhone().toLowerCase().compareTo(s2.getPhone().toLowerCase());
    }
}

@Service
public class StudentRepositoryService {
    private StudentRepository studentRepository;

    @Autowired
    public StudentRepositoryService(StudentRepository repository) {
        this.studentRepository = repository;
    }

    public Long getStudentsCount() {
        return studentRepository.count();
    }

    public Long getStudentsCountBy(String filterText) {
        String filter = filterText.toLowerCase();
        return getAllStudents().stream()
                .filter(student -> filter.isEmpty() || (
                        student.getId().toString().contains(filter)
                                || student.getFio().toLowerCase().contains(filter)
                                || student.getGroup().toLowerCase().contains(filter)
                                || student.getPhone().toLowerCase().contains(filter)
                ))
                .count();
    }

    public List<Student> getAllStudents() {
        Iterable<Student> students = studentRepository.findAll();
        List<Student> studentsList = new ArrayList<>();

        for (Student student : students) {
            studentsList.add(student);
        }

        return studentsList;
    }

    public List<Student> getAllStudents(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Student> studentsPaginated = studentRepository.findAll(pageable);
        return studentsPaginated.getContent();
    }

    public Student getStudentById(Long id) {
        Student student = getAllStudents().stream()
                .filter(element -> (element.getId() == id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("StudentRepositoryService: getStudentById - студент с id: " + id + " не найден"));
        return student;
    }

    public List<Student> getStudentsByGroup(String group) {
        List<Student> students = getAllStudents().stream()
                .filter(element -> (Objects.equals(element.getGroup(), group)))
                .toList();
        return students;
    }

    public List<Student> getStudentsFilteredSortedPaginated(int pageSize, int pageNumber, String filterText,
                                                            String sortCol, String sortDir) {
        System.out.println(pageSize + " " + pageNumber + " " + filterText + " " + sortCol + " " + sortDir);
        String filter = filterText.toLowerCase();
        Comparator<Student> comparator = new StudentIdComparator();

        if (!sortDir.isEmpty()) {
            switch (sortCol) {
                case "id": {
                    if (sortDir.equals("asc")) {
                        comparator = new StudentIdComparator();
                    } else {
                        comparator = new StudentIdComparator().reversed();
                    }
                    break;
                }
                case "fio": {
                    if (sortDir.equals("asc")) {
                        comparator = new StudentFIOComparator();
                    } else {
                        comparator = new StudentFIOComparator().reversed();
                    }
                    break;
                }
                case "group": {
                    if (sortDir.equals("asc")) {
                        comparator = new StudentGroupComparator();
                    } else {
                        comparator = new StudentGroupComparator().reversed();
                    }
                    break;
                }
                case "phone": {
                    if (sortDir.equals("asc")) {
                        comparator = new StudentPhoneComparator();
                    } else {
                        comparator = new StudentPhoneComparator().reversed();
                    }
                    break;
                }
                default: {
                    if (sortDir.equals("asc")) {
                        comparator = new StudentIdComparator();
                    } else {
                        comparator = new StudentIdComparator().reversed();
                    }
                }
            }
        } else {
            comparator = new StudentIdComparator();
        }

        return getAllStudents().stream()
                .filter(student -> filter.isEmpty() || (
                        student.getId().toString().contains(filter)
                                || student.getFio().toLowerCase().contains(filter)
                                || student.getGroup().toLowerCase().contains(filter)
                                || student.getPhone().toLowerCase().contains(filter)
                ))
                .sorted(comparator)
                .skip((long) pageSize * pageNumber)
                .limit(pageSize)
                .toList();
    }

    public PageImpl<Student> getStudentsFilteredSortedPaginatedPage(int pageSize, int pageNumber, String filterText,
                                                                    String sortCol, String sortDir) {
        String filter = filterText.toLowerCase();

        Sort sort;
        if (sortCol.isEmpty()) {
            sort = Sort.by(Sort.Direction.ASC, "id");
        } else {
            if (sortDir.equalsIgnoreCase("desc")) {
                sort = Sort.by(Sort.Direction.DESC, sortCol);
            } else {
                sort = Sort.by(Sort.Direction.ASC, sortCol);
            }
        }

        PageRequest pageable = PageRequest.of(pageNumber, pageSize, sort);

        List<Student> students = new ArrayList<>();
        for (Student student : studentRepository.findAll(sort)) {
            students.add(student);
        }
        students = students.stream()
                .filter(student -> filter.isEmpty() || (
                        student.getId().toString().contains(filter)
                                || student.getFio().toLowerCase().contains(filter)
                                || student.getGroup().toLowerCase().contains(filter)
                                || student.getPhone().toLowerCase().contains(filter)
                ))
                .skip((long) pageSize * pageNumber)
                .limit(pageSize)
                .toList();

        return new PageImpl<>(students, pageable, getStudentsCountBy(filter));
    }

    public Student addStudent(Student student) {
        student.setId(null);              // ключевая строка
        return studentRepository.save(student);
    }

    public Student updateStudent(Student updatedStudent) {
        Student student = getStudentById(updatedStudent.getId());
        student.setFio(updatedStudent.getFio());
        student.setGroup(updatedStudent.getGroup());
        student.setPhone(updatedStudent.getPhone());
        studentRepository.save(student);
        return student;
    }

    public Long deleteStudent(Long id) {
        studentRepository.delete(getStudentById(id));
        return id;
    }
}
