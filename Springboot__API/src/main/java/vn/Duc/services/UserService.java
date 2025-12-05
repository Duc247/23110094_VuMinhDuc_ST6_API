package vn.Duc.services;

import vn.Duc.entity.User;


public interface UserService {
	 User findByUsername(String username);

	 User findByUsernameAndPassword(String username, String password);

	 User findByUsernameAndEmail(String username, String email);

	 boolean existsById(String username);

	 void save(User user);
	 
}
