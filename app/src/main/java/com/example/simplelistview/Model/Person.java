package com.example.simplelistview.Model;
import java.text.SimpleDateFormat;
import java.util.Date;
public class Person {
    private String id;
    private String name;
    private String email;
    private String tinhthanh;
    private Date birthday;
    private String gender; // "Nam" hoặc "Nữ"

    public Person() {}

    public Person(String id, String name, String email, String tinhthanh, Date birthday, String gender) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.tinhthanh = tinhthanh;
        this.birthday = birthday;
        this.gender = gender;
    }

    public Person(String id, String name, String email, String tinhthanh, Date birthday) {
        this(id, name, email, tinhthanh, birthday, "Nam");
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTinhthanh() { return tinhthanh; }
    public void setTinhthanh(String tinhthanh) { this.tinhthanh = tinhthanh; }

    public Date getBirthday() { return birthday; }
    public void setBirthday(Date birthday) { this.birthday = birthday; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String dateStr = (birthday != null) ? sdf.format(birthday) : "N/A";
        return name + " - " + email + " - " + dateStr;
    }
}
