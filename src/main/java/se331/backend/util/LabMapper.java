package se331.backend.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
// Import the DTOs and Entities
import se331.backend.entity.NewsDTO;
import se331.backend.entity.NewsDetailDTO;
import se331.backend.entity.News;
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
    UserDTO toUserDTO(User user);
    List<UserDTO> toUserDTO(List<User> users);
    UserAuthDTO toUserAuthDTO(User user);

    // --- News Mappings (NEW) ---

    /**
     * Maps a News entity to a NewsDTO (for list view).
     * MapStruct will automatically use the toUserDTO(User user) method
     * to map the 'reporter' field from User to UserDTO.
     */
    NewsDTO toNewsDTO(News news);

    /**
     * Maps a list of News entities to a list of NewsDTOs.
     */
    List<NewsDTO> toNewsDTOList(List<News> newsList);

    /**
     * Maps a News entity to a NewsDetailDTO (for detail view).
     */
    NewsDetailDTO toNewsDetailDTO(News news);
}

