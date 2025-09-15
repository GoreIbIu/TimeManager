package pet.timetable.service;

import org.springframework.stereotype.Service;
import pet.timetable.entity.User;
import pet.timetable.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

}
