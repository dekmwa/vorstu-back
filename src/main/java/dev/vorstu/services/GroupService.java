package dev.vorstu.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import dev.vorstu.entity.Group;
import dev.vorstu.repositories.GroupRepository;

import java.util.List;
import java.util.Set;

@Service
public class GroupService {

    private final GroupRepository repo;

    private static final Set<String> ALLOWED_SORT = Set.of("id", "name");

    public GroupService(GroupRepository repo) {
        this.repo = repo;
    }

    public List<Group> getAll() {
        return repo.findAll();
    }

    public Page<Group> getAllFiltered(String filter,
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
        return repo.findAllFiltered(f, pageable);
    }

    public Group getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Группа не найдена: " + id));
    }

    public Group create(String name) {
        if (repo.existsByName(name)) {
            throw new IllegalArgumentException("Группа уже существует: " + name);
        }
        return repo.save(new Group(name));
    }

    public Group update(Long id, String name) {
        Group g = getById(id);
        g.setName(name);
        return repo.save(g);
    }

    public void delete(Long id) {
        repo.delete(getById(id));
    }
}