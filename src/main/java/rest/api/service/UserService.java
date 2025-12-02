package rest.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;
import rest.api.entity.User;
import rest.api.repo.UserRepo;

@Service
public class UserService {

	private final UserRepo userRepo;

	public UserService(UserRepo userRepo) {
		this.userRepo = userRepo;
	}
	
	public User createUser(User user) {
		return userRepo.save(user);
	}
	
	public List<User> saveAllUsers(List<User> users) {
		return userRepo.saveAll(users);
	}
	
	public Optional<User> getUser(Integer id) {
		Optional<User> user = userRepo.findById(id);
		return user;
	}
	
	public User updateUser(Integer id, User updated) {
	    return userRepo.findById(id)
	            .map(u -> {
	                u.setName(updated.getName());
	                return userRepo.save(u);
	            })
	            .orElseThrow(() -> new EntityNotFoundException("User not found"));
	}

	
	public void deleteUser(Integer id) {
		userRepo.deleteById(id);
	}
	
	public List<User> getAllUsers() {
        return userRepo.findAll();
    } 
}
