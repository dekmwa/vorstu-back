package dev.vorstu.controllers;

import dev.vorstu.dto.GroupDto;
import dev.vorstu.entity.Group;
import dev.vorstu.services.GroupService;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/groups")
public class GroupController {

    private final GroupService service;

    public GroupController(GroupService service) {
        this.service = service;
    }

    @GetMapping
    public Page<Group> list(@RequestParam(name = "filter", defaultValue = "") String filter,
                            @RequestParam(name = "sortCol", defaultValue = "id") String sortCol,
                            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir,
                            @RequestParam(name = "pageNumber", defaultValue = "0") int pageNumber,
                            @RequestParam(name = "pageSize", defaultValue = "10") int pageSize) {
        return service.getAllFiltered(filter, sortCol, sortDir, pageNumber, pageSize);
    }

    @GetMapping("/{id}")
    public Group getById(@PathVariable(name = "id") Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Group create(@RequestBody GroupDto req) {
        return service.create(req.getName());
    }

    @PutMapping("/{id}")
    public Group update(@PathVariable(name = "id") Long id, @RequestBody GroupDto req) {
        return service.update(id, req.getName());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable(name = "id") Long id) {
        service.delete(id);
    }
}