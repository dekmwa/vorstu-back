package dev.vorstu.professor;

import dev.vorstu.group.Group;
import jakarta.persistence.*;

@Entity
@Table(name = "group_professors",
        uniqueConstraints = @UniqueConstraint(columnNames = {"group_id", "professor_id"}))
public class GroupProfessor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    @ManyToOne(optional = false)
    @JoinColumn(name = "professor_id", nullable = false)
    private Professor professor;

    public GroupProfessor() {}
    public GroupProfessor(Group group, Professor professor) {
        this.group = group;
        this.professor = professor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Group getGroup() { return group; }
    public void setGroup(Group group) { this.group = group; }
    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }
}