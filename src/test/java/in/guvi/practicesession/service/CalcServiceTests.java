package in.guvi.practicesession.service;

import in.guvi.practicesession.dto.CalcRequestDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest // for normal class testing
public class CalcServiceTests {

    @Autowired
    private CalcService calcService;

//    @Test
//    public void testAdd() {
//        Double result = calcService.add(5.0, 5.0);
//        assertEquals(10.0, result);
//    }
//
//    @Test
//    public void testSub() {
//        Double result = calcService.sub(5.0, 5.0);
//        assertEquals(0.0, result);
//    }
//
//    @Test
//    public void testMult() {
//        Double result = calcService.mult(5.0, 5.0);
//        assertEquals(25.0, result);
//    }
//
//    @Test
//    public void testDiv() {
//        Double result = calcService.div(5.0, 5.0);
//        assertEquals(1.0, result);
//    }
//
//    @Test
//    public void testDivByZero() {
//        assertThrows(ArithmeticException.class, () -> calcService.div(5.0, 0.0));
//    }

//    @Test
//    public void testSqrRt() {
//        CalcRequestDto dto = new CalcRequestDto(2.0);
//        Double result = calcService.sqrRt(dto);
//        assertEquals(4.0, result);
//    }


}
