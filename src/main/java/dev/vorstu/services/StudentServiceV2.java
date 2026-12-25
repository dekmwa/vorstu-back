package dev.vorstu.services;

import dev.vorstu.dto.StudentDto;
import dev.vorstu.group.Group;
import dev.vorstu.group.GroupRepository;
import dev.vorstu.repositories.StudentRepositoryV2;
import dev.vorstu.student.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class StudentServiceV2 {
    private static final Set<String> ALLOWED_SORT = Set.of("id", "fio", "phone");
    StudentRepositoryV2 studentRepository;
    private final GroupRepository groupRepository;

    public StudentServiceV2(StudentRepositoryV2 studentRepository,
                            GroupRepository groupRepository) {
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
    }

    public Page<Student> getGroupmates(Jwt jwt,
                                       String filter,
                                       String sortCol,
                                       String sortDir,
                                       int pageNumber,
                                       int pageSize) {

        if (!ALLOWED_SORT.contains(sortCol)) sortCol = "id";
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortCol).descending()
                : Sort.by(sortCol).ascending();
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        String f = filter == null ? "" : filter;

        return studentRepository.getGroupmates(f,
                                                jwt.getClaim("group_id"),
                                                pageable);
    }

    public Page<Student> getByProfessorGroups(Jwt jwt,
                                       String filter,
                                       String sortCol,
                                       String sortDir,
                                       int pageNumber,
                                       int pageSize) {
        if (!ALLOWED_SORT.contains(sortCol))
            sortCol = "id";
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortCol).descending()
                : Sort.by(sortCol).ascending();
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        String f = filter == null ? "" : filter;

        List<Long> ids = jwt.getClaimAsStringList("professor_group_ids")
                .stream().map(Long::valueOf).toList();

        return studentRepository.findByGroupsFiltered(ids, f, pageable);
    }

    public Page<Student> getStudents(Jwt jwt,
                                       String filter,
                                       String sortCol,
                                       String sortDir,
                                       int pageNumber,
                                       int pageSize) {

        if (!ALLOWED_SORT.contains(sortCol))
            sortCol = "id";
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortCol).descending()
                : Sort.by(sortCol).ascending();
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        String f = filter == null ? "" : filter;

        return studentRepository.getStudents(f,
                                            pageable);
    }

    public Student getById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Студент не найден: " + id));
    }

    public Student update(Long id, StudentDto req) {
        Student student = getById(id);
        student.setFio(req.getFio());
        student.setPhone(req.getPhone());
        Group group = groupRepository.findById(req.getGroupId()).orElseThrow(
                () -> new IllegalArgumentException("Группа не найдена: "+req.getGroupId())
        );
        student.setGroup(group);
        return studentRepository.save(student);
    }

    public void delete(Long id) {
        studentRepository.delete(getById(id));
    }
}
