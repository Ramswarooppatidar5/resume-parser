package com.example.integratechat_gpt.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String email;
    private String linkedin;
    private String githube;
    private String portFolioLink;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
    private List<Education> education = new ArrayList<>();;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
    private List<Skill> skills = new ArrayList<>();

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
    private List<Experience> experience = new ArrayList<>();

    public long getId() {

        return id;
    }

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

    public void setId(long id) {
        this.id = id;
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

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", linkedin='" + linkedin + '\'' +
                ", githube='" + githube + '\'' +
                ", portFolioLink='" + portFolioLink + '\'' +
                ", education=" + education +
                ", skills=" + skills +
                ", experience=" + experience +
                '}';
    }
}
