package com.example.integratechat_gpt.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EducationDTO {
    private String degree;
    private String institude;
    private LocalDate startDate;
    private LocalDate endDate;

    public String getDegree() {
        return degree;
    }

    public String getInstitude() {
        return institude;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public void setInstitude(String institude) {
        this.institude = institude;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
