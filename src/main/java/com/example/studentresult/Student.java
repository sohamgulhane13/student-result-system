package com.example.studentresult;

public class Student {
    private Integer id;
    private String roll;
    private String name;
    private String clazz;
    private Integer year;
    private Integer marksTotal;
    private Integer marksObtained;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getRoll() { return roll; }
    public void setRoll(String roll) { this.roll = roll; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getClazz() { return clazz; }
    public void setClazz(String clazz) { this.clazz = clazz; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Integer getMarksTotal() { return marksTotal; }
    public void setMarksTotal(Integer marksTotal) { this.marksTotal = marksTotal; }

    public Integer getMarksObtained() { return marksObtained; }
    public void setMarksObtained(Integer marksObtained) { this.marksObtained = marksObtained; }
}
