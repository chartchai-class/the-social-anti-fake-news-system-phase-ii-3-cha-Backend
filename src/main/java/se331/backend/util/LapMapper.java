package se331.backend.util;

import org.mapstruct.factory.Mappers;
import se331.backend.entity.Comment;
import se331.backend.entity.CommentDTO;

import java.util.List;

public interface LapMapper {
    LapMapper INSTANCE = Mappers.getMapper(LapMapper.class);


    //CommentMapper
    CommentDTO getCommentDTO(Comment comment);
    List<CommentDTO> getCommentDTO(List<Comment> comments);
}
