package se331.backend.util;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import se331.backend.entity.Comment;
import se331.backend.entity.CommentDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LapMapper {


    //CommentMapper
    CommentDTO getCommentDTO(Comment comment);
    List<CommentDTO> getCommentDTO(List<Comment> comments);
}
