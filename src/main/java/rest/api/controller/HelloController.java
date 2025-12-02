package rest.api.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import rest.api.entity.User;
import rest.api.service.UserService;

@RestController
@RequestMapping("/users")
public class HelloController {
	
	    private final UserService service;

	    public HelloController(UserService service) {
	        this.service = service;
	    }

	    @GetMapping
	    public List<User> getUsers() {
	        return service.getAllUsers();
	    }

	    @PostMapping
	    public User addUser(@RequestBody User user) {
	        return service.createUser(user);
	    }
        @PostMapping("/addUsers")
	    public List<User> addUsers(@RequestBody List<User> users) {
	    	return service.saveAllUsers(users);
	    }
	    @GetMapping("/{id}")
	    public Optional<User> getUser(@PathVariable Integer id) {
	        return service.getUser(id);
	    }

	    @PutMapping("/{id}")
	    public User updateUser(@PathVariable Integer id, @RequestBody User user) {
	        return service.updateUser(id, user);
	    }

	    @DeleteMapping("/{id}")
	    public String delete(@PathVariable Integer id) {
	        service.deleteUser(id);
	        return "Deleted";
	    }
	}

