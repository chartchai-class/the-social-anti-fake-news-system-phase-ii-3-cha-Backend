package se331.backend.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers; // ADDED: Import for Mappers utility
import se331.backend.entity.NewsDTO;
import se331.backend.entity.NewsDetailDTO;
import se331.backend.entity.CommentDTO;
import se331.backend.entity.News;
import se331.backend.entity.Vote;
import se331.backend.security.user.UserDTO;
import se331.backend.security.auth.UserAuthDTO;
import se331.backend.security.user.User;

import java.util.List;

/**
 * Main MapStruct interface for the application.
 * MODIFIED: Changed componentModel to "default" and added static INSTANCE field
 * to match old lab structure.
 */
@Mapper(componentModel = "default") // Changed from "spring" to "default"
public interface LabMapper {

    // ADDED: Static accessor instance
    LabMapper INSTANCE = Mappers.getMapper(LabMapper.class);

    // --- User Mappings ---
    UserDTO toUserDTO(User user);
    List<UserDTO> toUserDTO(List<User> users);
    UserAuthDTO toUserAuthDTO(User user);

    // --- News Mappings ---
    NewsDTO toNewsDTO(News news);
    List<NewsDTO> toNewsDTOList(List<News> newsList);
    NewsDetailDTO toNewsDetailDTO(News news);

    // --- Comment/Vote Mappings ---
    @Mapping(source = "news.id", target = "newsId")
    @Mapping(source = "voter", target = "voter")
    CommentDTO toCommentDTO(Vote vote);
    List<CommentDTO> toCommentDTOList(List<Vote> votes);
}
