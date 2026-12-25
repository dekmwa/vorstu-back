// package dev.vorstu.professor;

// import dev.vorstu.dto.ProfessorDto;
// import org.springframework.data.domain.Page;
// import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/professors")
// public class ProfessorController {

//     private final ProfessorService service;

//     public ProfessorController(ProfessorService service) {
//         this.service = service;
//     }

//     @PreAuthorize("hasRole('ADMIN')")
//     @GetMapping
//     public Page<Professor> list(@RequestParam(defaultValue = "") String filter,
//                                 @RequestParam(defaultValue = "id") String sortCol,
//                                 @RequestParam(defaultValue = "asc") String sortDir,
//                                 @RequestParam(defaultValue = "0") int pageNumber,
//                                 @RequestParam(defaultValue = "10") int pageSize) {
//         return service.getAllFiltered(filter, sortCol, sortDir, pageNumber, pageSize);
//     }

//     @PreAuthorize("hasRole('ADMIN')")
//     @GetMapping("/{id}")
//     public Professor getById(@PathVariable Long id) {
//         return service.getById(id);
//     }

//     @PreAuthorize("hasRole('ADMIN')")
//     @PutMapping("/{id}")
//     public Professor update(@PathVariable Long id, @RequestBody ProfessorDto req) {
//         return service.update(id, req.getFio(), req.getPhone());
//     }

//     @PreAuthorize("hasRole('ADMIN')")
//     @DeleteMapping("/{id}")
//     public void delete(@PathVariable Long id) {
//         service.delete(id);
//     }

//     @PreAuthorize("hasRole('ADMIN')")
//     @PostMapping("/{profId}/groups/{groupId}")
//     public GroupProfessor assign(@PathVariable Long profId, @PathVariable Long groupId) {
//         return service.assignToGroup(profId, groupId);
//     }

//     @PreAuthorize("hasRole('ADMIN')")
//     @DeleteMapping("/{profId}/groups/{groupId}")
//     public void unassign(@PathVariable Long profId, @PathVariable Long groupId) {
//         service.unassignFromGroup(profId, groupId);
//     }

//     @PreAuthorize("hasRole('ADMIN')")
//     @GetMapping("/{profId}/groups")
//     public List<GroupProfessor> getGroups(@PathVariable Long profId) {
//         return service.getProfessorGroups(profId);
//     }
// }