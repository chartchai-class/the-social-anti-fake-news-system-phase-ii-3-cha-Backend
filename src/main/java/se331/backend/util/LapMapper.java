package se331.backend.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import se331.backend.entity.News;
import se331.backend.entity.NewsDTO;
import se331.backend.entity.Comment;
import se331.backend.entity.CommentDTO;
import java.util.List;

@Mapper
public interface LapMapper {
    LapMapper INSTANCE = Mappers.getMapper(LapMapper.class);

    NewsDTO getNewsDto(News news);
    List<NewsDTO> getNewsDto(List<News> newsList);

    @Mapping(source = "news.id", target = "newsId")
    CommentDTO getCommentDTO(Comment comment);
    List<CommentDTO> getCommentDTO(List<Comment> comments);
}
