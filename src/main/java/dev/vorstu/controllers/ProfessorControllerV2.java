package dev.vorstu.controllers;

import dev.vorstu.dto.ProfessorDto;
import dev.vorstu.professor.GroupProfessor;
import dev.vorstu.professor.Professor;
import dev.vorstu.services.ProfessorServiceV2;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professors")
public class ProfessorControllerV2 {

    private final ProfessorServiceV2 service;

    public ProfessorControllerV2(ProfessorServiceV2 service) {
        this.service = service;
    }

    @GetMapping("/all")
    public Page<Professor> getAll(@RequestParam(name = "filter", defaultValue = "") String filter,
                                @RequestParam(name = "sortCol", defaultValue = "id") String sortCol,
                                @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir,
                                @RequestParam(name = "pageNumber", defaultValue = "0") int pageNumber,
                                @RequestParam(name = "pageSize", defaultValue = "10") int pageSize) {
        return service.getAllFiltered(filter, sortCol, sortDir, pageNumber, pageSize);
    }

    @GetMapping("/{id}")
    public Professor getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Professor update(@PathVariable Long id, @RequestBody ProfessorDto req) {
        return service.update(id, req.getFio(), req.getPhone());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // @PostMapping("/{profId}/groups/{groupId}")
    // public GroupProfessor assign(@PathVariable Long profId, @PathVariable Long groupId) {
    //     return service.assignToGroup(profId, groupId);
    // }

    // @DeleteMapping("/{profId}/groups/{groupId}")
    // public void unassign(@PathVariable Long profId, @PathVariable Long groupId) {
    //     service.unassignFromGroup(profId, groupId);
    // }

    // @GetMapping("/{profId}/groups")
    // public List<GroupProfessor> getGroups(@PathVariable Long profId) {
    //     return service.getProfessorGroups(profId);
    // }
}