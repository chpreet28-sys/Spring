package Custom.Controller;

import Custom.Entity.User;
import Custom.Repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UserController {
    private final UserRepository repo;

    UserController(UserRepository repo){
        this.repo = repo;
    }

    @PostMapping("/addUser")
    public User addUser(@RequestBody User user){
        return repo.save(user);
    }

    @GetMapping("/getUser/{id}")
    public Optional<User> getUser(@PathVariable String id){
        return repo.findById(id);
    }
}
