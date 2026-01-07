package az.edu.itbrains.Aptekk.models;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "about_section")
public class AboutSection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String videoUrl;
    private Integer sortOrder;  // Integer olsun, sıralama üçün

    // BU SAHƏLƏR ƏLAVƏ OLUNMALIDIR!
    private Boolean isYouTube;
    private String videoId;

    @ManyToOne
    private About about;
}