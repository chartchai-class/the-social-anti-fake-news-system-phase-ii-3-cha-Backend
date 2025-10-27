package se331.backend.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import se331.backend.entity.News;
import se331.backend.entity.NewsDTO;
import se331.backend.entity.NewsDetailDTO;
import se331.backend.entity.Comment;
import se331.backend.entity.CommentDTO;
import se331.backend.entity.CommentPostDTO;
import se331.backend.security.auth.UserAuthDTO;
import se331.backend.security.user.User;
import se331.backend.security.user.UserDTO;

import java.util.List;

@Mapper(componentModel = "default")
public interface LabMapper {
    LabMapper INSTANCE = Mappers.getMapper(LabMapper.class);

    NewsDTO getNewsDto(News news);
    List<NewsDTO> getNewsDto(List<News> newsList);

    @Mapping(source = "votesFake", target = "votesFake")
    @Mapping(source = "votesNotFake", target = "votesNotFake")
    @Mapping(source = "comments", target = "comments")
    NewsDetailDTO getNewsDetailDTO(News news);

    @Mapping(source = "news.id", target = "newsId")
    @Mapping(expression = "java(comment.getVoter().getFirstname() + \" \" + comment.getVoter().getLastname())",
            target = "voterName")
    CommentDTO getCommentDTO(Comment comment);
    List<CommentDTO> getCommentDTO(List<Comment> comments);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "news", ignore = true)
    @Mapping(target = "voter", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    Comment toCommentEntity(CommentPostDTO dto);

    UserDTO toUserDTO(User user);
    List<UserDTO> toUserDTO(List<User> users);
    UserAuthDTO toUserAuthDTO(User user);

}

