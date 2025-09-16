package in.dp.main.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.dp.main.entities.User;
import in.dp.main.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public User createUser(User user) 
	{		
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {		
		return userRepository.findAll();
	}

	@Override
	public Optional<User> getUserDetails(int id) {
		
		return userRepository.findById(id);
	}

	@Override
	public User updateUserDetails(int id, User updatedUser) {
		User user = userRepository.findById(id).orElse(null);
		if(user != null) {
			return userRepository.save(updatedUser);
		}
		else {
			throw new RuntimeException("User not found with the id" + id);
		}
		
	}

	@Override
	public void deleteUser(int id) {
		userRepository.deleteById(id);		
	}

}
