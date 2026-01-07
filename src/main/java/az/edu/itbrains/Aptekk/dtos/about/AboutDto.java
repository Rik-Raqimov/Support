package az.edu.itbrains.Aptekk.dtos.about;

import lombok.Data;

import java.util.List;

@Data
public class AboutDto {
    private Long id;
    private String title;
    private String description;
    private List<AboutSectionDto> sections;  // Sections kolleksiyası
}

