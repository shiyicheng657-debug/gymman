package edu.wtbu.pojo;

import java.math.BigDecimal;

public class FitnessCourse {
    private String courseId;
    private String courseName;
    private String courseDesc;
    private String courseTime;
    private String courseLocation;
    private String coachId;
    private String coachName;
    private BigDecimal coursePrice;
    private Integer courseCapacity;
    private Integer bookedCount;

    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getCourseDesc() { return courseDesc; }
    public void setCourseDesc(String courseDesc) { this.courseDesc = courseDesc; }
    public String getCourseTime() { return courseTime; }
    public void setCourseTime(String courseTime) { this.courseTime = courseTime; }
    public String getCourseLocation() { return courseLocation; }
    public void setCourseLocation(String courseLocation) { this.courseLocation = courseLocation; }
    public String getCoachId() { return coachId; }
    public void setCoachId(String coachId) { this.coachId = coachId; }
    public String getCoachName() { return coachName; }
    public void setCoachName(String coachName) { this.coachName = coachName; }
    public BigDecimal getCoursePrice() { return coursePrice; }
    public void setCoursePrice(BigDecimal coursePrice) { this.coursePrice = coursePrice; }
    public Integer getCourseCapacity() { return courseCapacity; }
    public void setCourseCapacity(Integer courseCapacity) { this.courseCapacity = courseCapacity; }
    public Integer getBookedCount() { return bookedCount; }
    public void setBookedCount(Integer bookedCount) { this.bookedCount = bookedCount; }
}
