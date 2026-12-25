package dev.vorstu.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.vorstu.entity.GroupProfessor;
import dev.vorstu.services.GroupProfessorService;

@RestController
@RequestMapping("/group-professor")
public class GroupProfessorController {
    private final GroupProfessorService groupProfessorService;

    public GroupProfessorController(GroupProfessorService groupProfessorService) {
        this.groupProfessorService = groupProfessorService;
    }

    @PostMapping("/{profId}/groups/{groupId}")
    public GroupProfessor assign(@PathVariable(name = "profId") Long profId, @PathVariable(name = "groupId") Long groupId) {
        return groupProfessorService.assignToGroup(profId, groupId);
    }

    @DeleteMapping("/{profId}/groups/{groupId}")
    public void unassign(@PathVariable(name = "profId") Long profId, @PathVariable(name = "groupId") Long groupId) {
        groupProfessorService.unassignFromGroup(profId, groupId);
    }

    @GetMapping("/{profId}/groups")
    public List<GroupProfessor> getGroups(@PathVariable(name = "profId") Long profId) {
        return groupProfessorService.getProfessorGroups(profId);
    }
}