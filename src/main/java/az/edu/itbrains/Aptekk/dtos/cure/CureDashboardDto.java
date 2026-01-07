package az.edu.itbrains.Aptekk.dtos.cure;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CureDashboardDto {
    private Long id;
    private String title;
    private float price;
    private String imageUrl;
}
