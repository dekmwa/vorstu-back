package dev.vorstu.group;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupService {

    private final GroupRepository repo;

    public GroupService(GroupRepository repo) {
        this.repo = repo;
    }

    public List<Group> getAll() {
        return repo.findAll();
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