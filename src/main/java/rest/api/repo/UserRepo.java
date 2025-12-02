package rest.api.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import rest.api.entity.User;

public interface UserRepo extends JpaRepository<User, Integer>{

}
