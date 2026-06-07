package com.management.sms.dto.request;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class CourseRequest {

    @NotBlank(message = "Course name can't be empty")
    private String name;

    private String description;
    private String courseType;
    private String duration;
    private List<String> topics;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCourseType() { return courseType; }
    public void setCourseType(String courseType) { this.courseType = courseType; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public List<String> getTopics() { return topics; }
    public void setTopics(List<String> topics) { this.topics = topics; }
}
