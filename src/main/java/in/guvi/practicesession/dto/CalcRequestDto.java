package in.guvi.practicesession.dto;

import lombok.*;

@Data
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CalcRequestDto {
    private Double a;
    private Double b;
}
