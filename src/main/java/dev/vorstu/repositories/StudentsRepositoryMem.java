package dev.vorstu.repositories;

import dev.vorstu.dto.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentsRepositoryMem {
    private Long counter = 0L;
    private Long generateId() { return counter++; }
    private final List<Student> students = new ArrayList<>();


}
