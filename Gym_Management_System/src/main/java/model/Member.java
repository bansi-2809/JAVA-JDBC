package model;

import java.util.Date;

public class Member {
    private int id;
    private String name;
    private int age;
    private String contact;
    private String plan;
    private Date joinDate;

    public Member(int id, String name, int age, String contact, String plan, Date joinDate) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.plan = plan;
        this.joinDate = joinDate;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getContact() { return contact; }
    public String getPlan() { return plan; }
    public Date getJoinDate() { return joinDate; }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", contact='" + contact + '\'' +
                ", plan='" + plan + '\'' +
                ", joinDate=" + joinDate +
                '}';
    }
}
