package dev.vorstu.group;

import dev.vorstu.dto.GroupDto;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/groups")
public class GroupController {

    private final GroupService service;

    public GroupController(GroupService service) {
        this.service = service;
    }

    @GetMapping
    public Page<Group> list(@RequestParam(defaultValue = "") String filter,
                            @RequestParam(defaultValue = "id") String sortCol,
                            @RequestParam(defaultValue = "asc") String sortDir,
                            @RequestParam(defaultValue = "0") int pageNumber,
                            @RequestParam(defaultValue = "10") int pageSize) {
        return service.getAllFiltered(filter, sortCol, sortDir, pageNumber, pageSize);
    }

    @GetMapping("/{id}")
    public Group getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Group create(@RequestBody GroupDto req) {
        return service.create(req.getName());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Group update(@PathVariable Long id, @RequestBody GroupDto req) {
        return service.update(id, req.getName());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}