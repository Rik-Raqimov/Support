package az.edu.itbrains.Aptekk.dtos.team;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class TeamDto {
    private Long id;
    private String name;
    private String position;
    private String description;
    private String imageUrl;
}