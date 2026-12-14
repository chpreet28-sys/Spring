package Custom;

import Custom.Controller.UserController;
import Custom.Entity.User;
import Custom.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class MyApplication {

    @RequestMapping("/")
    String home(){
        return "hello";
    }
//    @Value("${spring.mongodb.uri}")
//    private String url;

    public static void main(String[] args) {
        SpringApplication.run(MyApplication.class, args);

//        User user = new User(21,"preet","1234567890");
//        UserController controller = new UserController(new UserRepository());
    }


}
