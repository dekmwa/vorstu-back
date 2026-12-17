package dev.vorstu.dto;


public class StudentDto extends UserDto {

    private String fio;

    private String phone;

    private Long groupId;

    public String getFio() { return fio; }
    public void setFio(String f) { this.fio = f; }
    public String getPhone() { return phone; }
    public void setPhone(String p) { this.phone = p; }
    public Long getGroupId() { return groupId; }
    public void setGroupId(Long g) { this.groupId = g; }
}