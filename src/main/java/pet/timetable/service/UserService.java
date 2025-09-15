package pet.timetable.service;

import org.springframework.stereotype.Service;
import pet.timetable.dto.request.RegistrationRequestDTO;
import pet.timetable.dto.request.UpdateRequestDTO;
import pet.timetable.dto.response.UserDTO;
import pet.timetable.entity.User;
import pet.timetable.mapper.UserMapper;
import pet.timetable.repository.UserRepository;

import java.util.List;

//TODO MESSAGES
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    //TODO Custom Exception 1
    public UserDTO getUser(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return UserMapper.UserToDTO(user);
    }

    //TODO Hash Password
    public UserDTO createUser(RegistrationRequestDTO request){
        String password = request.getPassword();
        User user = new User(request.getUsername(), password, request.getEmail());
        userRepository.save(user);
        return UserMapper.UserToDTO(user);
    }

    //TODO Custom Exception 2
    public UserDTO updateUser(Long id, UpdateRequestDTO request){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (request.getUsername()!=null){
            user.setUsername(request.getUsername());
        }
        if (request.getEmail()!=null){
            user.setEmail(request.getEmail());
        }
        if (request.getPassword()!=null){
            user.setPassword(request.getPassword());
        }
        user = userRepository.save(user);
        return UserMapper.UserToDTO(user);
    }

    //TODO Custom Exception 3 + Message
    public void deleteUser(Long id){
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }
}
