package com.student;

public class Student {
    private String id, name, phone, birthday, classId;
    private String imageUri;
    public Student(String id, String name, String phone, String birthday, String classId, String imageUri) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.birthday = birthday;
        this.classId = classId;
        this.imageUri = imageUri;
    }

    public String getImageUri() { return imageUri; }
    public void setImageUri(String imageUri) { this.imageUri = imageUri; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getBirthday() { return birthday; }
    public void setBirthday(String birthday) { this.birthday = birthday; }
    public String getClassId() { return classId; }
    public void setClassId(String classId) { this.classId = classId; }

}