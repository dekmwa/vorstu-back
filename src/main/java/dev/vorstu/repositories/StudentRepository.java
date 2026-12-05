package dev.vorstu.repositories;

import dev.vorstu.dto.Student;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface StudentRepository extends PagingAndSortingRepository<Student,
        Long>, CrudRepository<Student, Long> {
}
