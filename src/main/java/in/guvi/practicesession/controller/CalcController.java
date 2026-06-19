package in.guvi.practicesession.controller;

import in.guvi.practicesession.dto.CalcRequestDto;
import in.guvi.practicesession.service.CalcService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calc")
public class CalcController {

    @Autowired
    private CalcService calcService;

    @PostMapping("/add")
    public Double calcAdd(@RequestBody CalcRequestDto dto) {
        return calcService.add(dto.getA(), dto.getB());
    }
}
