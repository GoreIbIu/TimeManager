package pet.timetable.controller;

import org.springframework.web.bind.annotation.*;
import pet.timetable.dto.request.RegistrationRequestDTO;
import pet.timetable.dto.request.UpdateRequestDTO;
import pet.timetable.dto.response.UserDTO;
import pet.timetable.entity.User;
import pet.timetable.service.UserService;

import java.util.List;

@RestController
@RequestMapping(path = "api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> printAllUsers(){
        return userService.getAllUsers();
    }

    @PostMapping
    public UserDTO Register(@RequestBody RegistrationRequestDTO request){
        return userService.createUser(request);
    }

    @GetMapping("/{id}")
    public UserDTO GetUser(@PathVariable Long id){
        return userService.getUser(id);
    }

    @PatchMapping("/{id}")
    public UserDTO ModifyUser(@PathVariable Long id,
                              @RequestBody UpdateRequestDTO request){
        return userService.updateUser(id,request);
    }

    @DeleteMapping("/{id}")
    public void DeleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }

}
