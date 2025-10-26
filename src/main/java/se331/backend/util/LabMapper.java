package se331.backend.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import se331.backend.security.user.UserDTO;
import se331.backend.security.auth.UserAuthDTO;
import se331.backend.security.user.User;

import java.util.List;

/**
 * Main MapStruct interface for the application.
 * Using componentModel = "spring" allows this mapper to be injected as a bean.
 */
@Mapper(componentModel = "spring")
public interface LabMapper {

    // --- User Mappings ---

    /**
     * Maps a User entity to a simplified UserDTO.
     */
    UserDTO toUserDTO(User user);

    /**
     * Maps a list of User entities to a list of UserDTOs.
     */
    List<UserDTO> toUserDTO(List<User> users);

    /**
     * Maps a User entity to the UserAuthDTO, including email and roles.
     * The fields (firstname, lastname, email, profileImageUrl, roles)
     * match by name, so no explicit @Mapping is needed.
     */
    UserAuthDTO toUserAuthDTO(User user);

    // We will add mappings for News, Votes, and Comments here later.

}
