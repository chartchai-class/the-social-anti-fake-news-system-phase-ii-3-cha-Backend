package se331.backend.util;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import se331.backend.entity.Comment;
import se331.backend.entity.CommentDTO;
import se331.backend.entity.CommentPostDTO;
import se331.backend.entity.News;
import se331.backend.entity.NewsDTO;
import se331.backend.entity.NewsDetailDTO;
import se331.backend.security.auth.UserAuthDTO;
import se331.backend.security.user.Role;
import se331.backend.security.user.User;
import se331.backend.security.user.UserDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-30T16:34:21+0700",
    comments = "version: 1.6.0, compiler: javac, environment: Java 17.0.16 (Ubuntu)"
)
@Component
public class LabMapperImpl implements LabMapper {

    @Override
    public NewsDTO getNewsDto(News news) {
        if ( news == null ) {
            return null;
        }

        NewsDTO.NewsDTOBuilder newsDTO = NewsDTO.builder();

        newsDTO.id( news.getId() );
        newsDTO.topic( news.getTopic() );
        newsDTO.shortDetail( news.getShortDetail() );
        newsDTO.imageNews( news.getImageNews() );
        newsDTO.status( news.getStatus() );
        newsDTO.reporter( toUserDTO( news.getReporter() ) );
        newsDTO.createdAt( news.getCreatedAt() );

        return newsDTO.build();
    }

    @Override
    public List<NewsDTO> getNewsDto(List<News> newsList) {
        if ( newsList == null ) {
            return null;
        }

        List<NewsDTO> list = new ArrayList<NewsDTO>( newsList.size() );
        for ( News news : newsList ) {
            list.add( getNewsDto( news ) );
        }

        return list;
    }

    @Override
    public NewsDetailDTO getNewsDetailDTO(News news) {
        if ( news == null ) {
            return null;
        }

        NewsDetailDTO.NewsDetailDTOBuilder newsDetailDTO = NewsDetailDTO.builder();

        newsDetailDTO.votesFake( news.getVotesFake() );
        newsDetailDTO.votesNotFake( news.getVotesNotFake() );
        newsDetailDTO.comments( getCommentDTO( news.getComments() ) );
        newsDetailDTO.id( news.getId() );
        newsDetailDTO.topic( news.getTopic() );
        newsDetailDTO.shortDetail( news.getShortDetail() );
        newsDetailDTO.fullDetail( news.getFullDetail() );
        newsDetailDTO.imageNews( news.getImageNews() );
        newsDetailDTO.status( news.getStatus() );
        newsDetailDTO.reporter( toUserDTO( news.getReporter() ) );
        newsDetailDTO.createdAt( news.getCreatedAt() );

        return newsDetailDTO.build();
    }

    @Override
    public CommentDTO getCommentDTO(Comment comment) {
        if ( comment == null ) {
            return null;
        }

        CommentDTO.CommentDTOBuilder commentDTO = CommentDTO.builder();

        commentDTO.newsId( commentNewsId( comment ) );
        commentDTO.voterProfileImage( commentVoterProfileImageUrl( comment ) );
        commentDTO.id( comment.getId() );
        commentDTO.vote( comment.getVote() );
        commentDTO.comment( comment.getComment() );
        commentDTO.createdAt( comment.getCreatedAt() );
        List<String> list = comment.getImageUrl();
        if ( list != null ) {
            commentDTO.imageUrl( new ArrayList<String>( list ) );
        }

        commentDTO.voterName( comment.getVoter().getFirstname() + " " + comment.getVoter().getLastname() );

        return commentDTO.build();
    }

    @Override
    public List<CommentDTO> getCommentDTO(List<Comment> comments) {
        if ( comments == null ) {
            return null;
        }

        List<CommentDTO> list = new ArrayList<CommentDTO>( comments.size() );
        for ( Comment comment : comments ) {
            list.add( getCommentDTO( comment ) );
        }

        return list;
    }

    @Override
    public Comment toCommentEntity(CommentPostDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Comment.CommentBuilder comment = Comment.builder();

        comment.vote( dto.getVote() );
        comment.comment( dto.getComment() );
        List<String> list = dto.getImageUrl();
        if ( list != null ) {
            comment.imageUrl( new ArrayList<String>( list ) );
        }

        return comment.build();
    }

    @Override
    public UserDTO toUserDTO(User user) {
        if ( user == null ) {
            return null;
        }

        UserDTO.UserDTOBuilder userDTO = UserDTO.builder();

        userDTO.id( user.getId() );
        userDTO.firstname( user.getFirstname() );
        userDTO.lastname( user.getLastname() );
        userDTO.email( user.getEmail() );
        List<Role> list = user.getRoles();
        if ( list != null ) {
            userDTO.roles( new ArrayList<Role>( list ) );
        }
        userDTO.profileImageUrl( user.getProfileImageUrl() );

        return userDTO.build();
    }

    @Override
    public List<UserDTO> toUserDTO(List<User> users) {
        if ( users == null ) {
            return null;
        }

        List<UserDTO> list = new ArrayList<UserDTO>( users.size() );
        for ( User user : users ) {
            list.add( toUserDTO( user ) );
        }

        return list;
    }

    @Override
    public UserAuthDTO toUserAuthDTO(User user) {
        if ( user == null ) {
            return null;
        }

        UserAuthDTO.UserAuthDTOBuilder userAuthDTO = UserAuthDTO.builder();

        userAuthDTO.id( user.getId() );
        userAuthDTO.firstname( user.getFirstname() );
        userAuthDTO.lastname( user.getLastname() );
        userAuthDTO.email( user.getEmail() );
        userAuthDTO.profileImageUrl( user.getProfileImageUrl() );
        List<Role> list = user.getRoles();
        if ( list != null ) {
            userAuthDTO.roles( new ArrayList<Role>( list ) );
        }

        return userAuthDTO.build();
    }

    private Long commentNewsId(Comment comment) {
        News news = comment.getNews();
        if ( news == null ) {
            return null;
        }
        return news.getId();
    }

    private String commentVoterProfileImageUrl(Comment comment) {
        User voter = comment.getVoter();
        if ( voter == null ) {
            return null;
        }
        return voter.getProfileImageUrl();
    }
}
