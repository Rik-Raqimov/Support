
package az.edu.itbrains.Aptekk.dtos.cure;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CureUpdateDto {
    private Long id;
    private String title;
    private String description;
    private float price;
    private String orderingInformation;
    private String Specifications;
    private String imageUrl;


}
