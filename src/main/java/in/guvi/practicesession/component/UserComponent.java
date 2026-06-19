package in.guvi.practicesession.component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton") // singleton - static bean creation, prototype - dynamic bean creation when we invoke the object
public class UserComponent {

    @PostConstruct
    public void init() {
        System.out.println("User component bean is created");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("User component bean is destroyed");
    }
}
