// package dev.vorstu.student;

// import dev.vorstu.professor.GroupProfessorRepository;
// import dev.vorstu.professor.ProfessorRepository;
// import org.springframework.stereotype.Component;

// @Component("studentSecurity")
// public class StudentSecurity {

//     private final StudentRepository studentRepo;
//     private final ProfessorRepository profRepo;
//     private final GroupProfessorRepository gpRepo;

//     public StudentSecurity(StudentRepository studentRepo,
//                            ProfessorRepository profRepo,
//                            GroupProfessorRepository gpRepo) {
//         this.studentRepo = studentRepo;
//         this.profRepo = profRepo;
//         this.gpRepo = gpRepo;
//     }

//     public boolean isInProfessorGroup(Long studentId, String username) {
//         Student s = studentRepo.findById(studentId).orElse(null);
//         if (s == null || s.getGroup() == null) return false;
//         Long profId = profRepo.findByUserUsername(username)
//                 .map(p -> p.getId())
//                 .orElse(null);
//         if (profId == null) return false;
//         return gpRepo.existsByGroupIdAndProfessorId(s.getGroup().getId(), profId);
//     }

//     public boolean isSelf(Long studentId, String username) {
//         Student s = studentRepo.findById(studentId).orElse(null);
//         return s != null && s.getUser() != null && s.getUser().getUsername().equals(username);
//     }

//     public boolean canView(Long studentId, String username, boolean isAdmin, boolean isProfessor) {
//         Student s = studentRepo.findById(studentId).orElse(null);
//         if (s == null) return false;
//         if (isAdmin) return true;
//         if (isProfessor) return isInProfessorGroup(studentId, username);
//         return isSelf(studentId, username)
//                 || (s.getGroup() != null && studentRepo.findByUserUsername(username)
//                 .map(me -> me.getGroup().getId().equals(s.getGroup().getId()))
//                 .orElse(false));
//     }

//     public boolean isInStudentGroup(Long studentId, String username) {
//         Student target = studentRepo.findById(studentId).orElse(null);
//         if (target == null || target.getGroup() == null) return false;
//         return studentRepo.findByUserUsername(username)
//                 .map(me -> me.getGroup().getId().equals(target.getGroup().getId()))
//                 .orElse(false);
//     }
// }