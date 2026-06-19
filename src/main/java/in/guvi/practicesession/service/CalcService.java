package in.guvi.practicesession.service;

import in.guvi.practicesession.dto.CalcRequestDto;
import org.springframework.stereotype.Service;

@Service
public class CalcService {

    public Double add(Double a, Double b) {
        return a+b;
    }

    public Double sub(Double a, Double b) {
        return a-b;
    }

    public Double mult(Double a, Double b) {
        return a*b;
    }

    public Double div(Double a, Double b) {
        return a/b;
    }

    public Double sqrRt(CalcRequestDto dto) {
        return dto.getA() * dto.getA();
    }
}
