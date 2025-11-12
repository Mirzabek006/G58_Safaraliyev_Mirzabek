package entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Albums {
    private Long id;
    private String title;
    private String releaseYear;
    private Double price;
    private Singer singer;
}
