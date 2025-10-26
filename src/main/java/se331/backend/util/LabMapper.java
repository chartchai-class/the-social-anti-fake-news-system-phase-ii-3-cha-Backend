package se331.backend.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import se331.backend.security.user.UserDTO;
import se331.backend.security.auth.UserAuthDTO;
import se331.backend.security.user.User;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LabMapper {


    UserDTO toUserDTO(User user);

    List<UserDTO> toUserDTO(List<User> users);

    UserAuthDTO toUserAuthDTO(User user);

    // We will add mappings for News, Votes, and Comments here later.

}
