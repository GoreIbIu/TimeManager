package pet.timetable.mapper;

import pet.timetable.dto.response.UserDTO;
import pet.timetable.entity.User;

public class UserMapper {
    public static UserDTO UserToDTO(User user){
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        return dto;
    }
}
