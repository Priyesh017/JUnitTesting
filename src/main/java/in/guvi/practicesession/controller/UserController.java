package in.guvi.practicesession.controller;

import in.guvi.practicesession.component.UserComponent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UserController {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private UserComponent userComponent; // bean stored here

    @GetMapping("/")
    public Object getInfo() {

        UserComponent b1 = context.getBean(UserComponent.class);
        UserComponent b2 = context.getBean(UserComponent.class);

        return Map.of("b1", b1.toString(), "b2", b2.toString()) ;
    }
}
