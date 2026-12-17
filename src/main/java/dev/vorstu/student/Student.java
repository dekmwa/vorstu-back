package dev.vorstu.student;

import dev.vorstu.group.Group;
import dev.vorstu.user.AppUser;
import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fio;

    @Column(name = "phone")
    private String phone;

    @ManyToOne(optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private AppUser user;

    public Student() {}

    public Student(String fio, Group group, String phone, AppUser user) {
        this.fio = fio;
        this.group = group;
        this.phone = phone;
        this.user = user;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFio() { return fio; }
    public void setFio(String fio) { this.fio = fio; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Group getGroup() { return group; }
    public void setGroup(Group group) { this.group = group; }
    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }
}