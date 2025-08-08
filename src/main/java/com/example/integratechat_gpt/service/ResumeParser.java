package com.example.integratechat_gpt.service;

import com.example.integratechat_gpt.dto.EducationDTO;
import com.example.integratechat_gpt.dto.ExperienceDTO;
import com.example.integratechat_gpt.dto.SkillDTO;
import com.example.integratechat_gpt.dto.UserDTO;
import com.example.integratechat_gpt.entity.Education;
import com.example.integratechat_gpt.entity.Experience;
import com.example.integratechat_gpt.entity.Skill;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ResumeParser {

    public static UserDTO parseResumeText(String jsonString) {
        UserDTO user = new UserDTO();

        // 1. Extract full name
        Matcher nameMatcher = Pattern.compile("\"fullName\"\\s*:\\s*\"([^\"]+)\"").matcher(jsonString);
        if (nameMatcher.find()) user.setName(nameMatcher.group(1));

        // 2. Extract GitHub
        Matcher gitMatcher = Pattern.compile("\"githube\"\\s*:\\s*\"([^\"]*)\"").matcher(jsonString);
        if (gitMatcher.find()) user.setGithube(gitMatcher.group(1));

        // 3. Extract LinkedIn
        Matcher linkedinMatcher = Pattern.compile("\"linkedIn\"\\s*:\\s*\"([^\"]*)\"").matcher(jsonString);
        if (linkedinMatcher.find()) user.setLinkedin(linkedinMatcher.group(1));

        // 4. Extract skills
        Matcher skillMatcher = Pattern.compile("\"skills\"\\s*:\\s*\\[(.*?)\\]").matcher(jsonString);
        if (skillMatcher.find()) {
            String skillsBlock = skillMatcher.group(1);
            Matcher skillItem = Pattern.compile("\"([^\"]+)\"").matcher(skillsBlock);
            while (skillItem.find()) {
                SkillDTO skillDTO = new SkillDTO();
                skillDTO.setSkillName(skillItem.group(1));
                Skill skill = new Skill();
                skill.setSkillName(skillDTO.getSkillName());
                user.getSkills().add(skill);
            }
        }

        // 5. Extract education
        Matcher eduMatcher = Pattern.compile("\\{\\s*\"degree\"\\s*:\\s*\"(.*?)\",\\s*\"stream\".*?\"collage\"\\s*:\\s*\"(.*?)\",.*?\"year\"\\s*:\\s*\"(\\d{4})\"\\s*\\}").matcher(jsonString);
        while (eduMatcher.find()) {
//            EducationDTO edu = new EducationDTO();
//            edu.setDegree(eduMatcher.group(1));
//            edu.setInstitude(eduMatcher.group(2));
//            edu.setStartDate(LocalDate.of(Integer.parseInt(eduMatcher.group(3)) - 4, 6, 1)); // rough estimate
//            edu.setEndDate(LocalDate.of(Integer.parseInt(eduMatcher.group(3)), 5, 31));
//            user.getEducation().add(edu);

            Education edu = new Education();
            edu.setDegree(eduMatcher.group(1));
            edu.setInstitude(eduMatcher.group(2));// Make sure spelling matches your entity field

            int gradYear = Integer.parseInt(eduMatcher.group(3));
            edu.setStartDate(LocalDate.of(gradYear - 4, 6, 1)); // approx start: June, 4 years before grad
            edu.setEndDate(LocalDate.of(gradYear, 5, 31));      // end: May, grad year
            user.getEducation().add(edu);
//            educationRepository.save(edu);
        }

        // 6. Extract work experience
        Matcher expMatcher = Pattern.compile("\\{\\s*\"companyName\"\\s*:\\s*\"(.*?)\",\\s*\"role\"\\s*:\\s*\"(.*?)\",\\s*\"startDate\"\\s*:\\s*\"(.*?)\",\\s*\"endDate\"\\s*:\\s*\"(.*?)\"").matcher(jsonString);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM yyyy", Locale.ENGLISH);
        while (expMatcher.find()) {
//            ExperienceDTO exp = new ExperienceDTO();
//            exp.setCompanyName(expMatcher.group(1));
//            exp.setRole(expMatcher.group(2));
//            try {
//                exp.setStartDate(YearMonth.parse(expMatcher.group(3), formatter).atDay(1));
//                exp.setEndDate(YearMonth.parse(expMatcher.group(4), formatter).atEndOfMonth());
//            } catch (DateTimeParseException e) {
//                // fallback if date parse fails
//            }
//            user.getExperience().add(exp);

            Experience exp = new Experience();
            exp.setCompanyName(expMatcher.group(1));
            exp.setRole(expMatcher.group(2));
            try {
                exp.setStartDate(YearMonth.parse(expMatcher.group(3), formatter).atDay(1));
                exp.setEndDate(YearMonth.parse(expMatcher.group(4), formatter).atEndOfMonth());
            } catch (DateTimeParseException e) {
                // fallback if date parse fails
            }
            user.getExperience().add(exp);
        }

        return user;
    }
}

