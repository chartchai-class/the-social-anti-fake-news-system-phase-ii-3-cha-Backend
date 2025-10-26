package se331.backend.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import se331.backend.entity.NewsDTO;
import se331.backend.entity.NewsDetailDTO;
import se331.backend.entity.CommentDTO;
import se331.backend.entity.News;
import se331.backend.entity.Vote;
import se331.backend.security.user.UserDTO;
import se331.backend.security.auth.UserAuthDTO;
import se331.backend.security.user.User;

import java.util.List;

@Mapper(componentModel = "default")
public interface LabMapper {

    LabMapper INSTANCE = Mappers.getMapper(LabMapper.class);

    UserDTO toUserDTO(User user);
    List<UserDTO> toUserDTO(List<User> users);
    UserAuthDTO toUserAuthDTO(User user);

    NewsDTO toNewsDTO(News news);
    List<NewsDTO> toNewsDTOList(List<News> newsList);
    NewsDetailDTO toNewsDetailDTO(News news);

    @Mapping(source = "news.id", target = "newsId")
    @Mapping(source = "voter", target = "voter")
    CommentDTO toCommentDTO(Vote vote);
    List<CommentDTO> toCommentDTOList(List<Vote> votes);
}
