package com.example.integratechat_gpt.dto;

import lombok.Data;

@Data
public class SkillDTO {
    private String skillName;

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getSkillName() {
        return skillName;
    }
}
