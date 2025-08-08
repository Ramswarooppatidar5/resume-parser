package com.example.integratechat_gpt.dto;

import com.example.integratechat_gpt.entity.Education;
import com.example.integratechat_gpt.entity.Experience;
import com.example.integratechat_gpt.entity.Skill;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Data
public class UserDTO {
    private String name;
    private String email;
    private String linkedin;
    private String githube;
    private String portFolioLink;
    private List<Education> education = new ArrayList<>();
    private List<Skill> skills = new ArrayList<>();
    private List<Experience> experience = new ArrayList<>();

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getLinkedin() {
        return linkedin;
    }

    public String getGithube() {
        return githube;
    }

    public String getPortFolioLink() {
        return portFolioLink;
    }

    public List<Education> getEducation() {
        return education;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public List<Experience> getExperience() {
        return experience;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setLinkedin(String linkedin) {
        this.linkedin = linkedin;
    }

    public void setGithube(String githube) {
        this.githube = githube;
    }

    public void setPortFolioLink(String portFolioLink) {
        this.portFolioLink = portFolioLink;
    }

    public void setEducation(List<Education> education) {
        this.education = education;
    }

    public void setSkills(List<Skill> skills) {
        this.skills = skills;
    }

    public void setExperience(List<Experience> experience) {
        this.experience = experience;
    }

}
