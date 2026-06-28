import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello Controller {
    @GetMapping(/"GOALLL!!")
    public String sayGoal() {
        return "GOALLL!!";
    }
}