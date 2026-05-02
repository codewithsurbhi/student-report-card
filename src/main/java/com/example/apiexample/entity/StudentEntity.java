package com.example.apiexample.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String academicYear;
    private String className;
    private String section;
    private String studentName;
    private String address;

    // ================= SUBJECT MARKS =================
    private Integer english;
    private Integer hindi;
    private Integer maths;
    private Integer science;
    private Integer socialScience;

    // ================= RESULT =================
    private Integer totalMarks;
    private Double percentage;
    private String grade;

    // ✅ Default Constructor
    public StudentEntity() {
    }

    // ✅ Parameterized Constructor
    public StudentEntity(Long id, String academicYear, String className, String section,
                         String studentName, String address,
                         Integer english, Integer hindi, Integer maths,
                         Integer science, Integer socialScience) {
        this.id = id;
        this.academicYear = academicYear;
        this.className = className;
        this.section = section;
        this.studentName = studentName;
        this.address = address;
        this.english = english;
        this.hindi = hindi;
        this.maths = maths;
        this.science = science;
        this.socialScience = socialScience;
        calculateResult();
    }

    // ================= GETTERS =================

    public Long getId() {
        return id;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public String getClassName() {
        return className;
    }

    public String getSection() {
        return section;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getAddress() {
        return address;
    }

    public Integer getEnglish() {
        return english;
    }

    public Integer getHindi() {
        return hindi;
    }

    public Integer getMaths() {
        return maths;
    }

    public Integer getScience() {
        return science;
    }

    public Integer getSocialScience() {
        return socialScience;
    }

    public Integer getTotalMarks() {
        return totalMarks;
    }

    public Double getPercentage() {
        return percentage;
    }

    public String getGrade() {
        return grade;
    }

    // ================= SETTERS =================

    public void setId(Long id) {
        this.id = id;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEnglish(Integer english) {
        this.english = english;
        calculateResult();
    }

    public void setHindi(Integer hindi) {
        this.hindi = hindi;
        calculateResult();
    }

    public void setMaths(Integer maths) {
        this.maths = maths;
        calculateResult();
    }

    public void setScience(Integer science) {
        this.science = science;
        calculateResult();
    }

    public void setSocialScience(Integer socialScience) {
        this.socialScience = socialScience;
        calculateResult();
    }

    // ================= CALCULATION LOGIC =================

    private void calculateResult() {
        if (english != null && hindi != null && maths != null && science != null && socialScience != null) {

            this.totalMarks = english + hindi + maths + science + socialScience;
            this.percentage = totalMarks / 5.0;

            if (percentage >= 90) {
                this.grade = "A+";
            } else if (percentage >= 75) {
                this.grade = "A";
            } else if (percentage >= 60) {
                this.grade = "B";
            } else if (percentage >= 50) {
                this.grade = "C";
            } else {
                this.grade = "Fail";
            }
        }
    }
}