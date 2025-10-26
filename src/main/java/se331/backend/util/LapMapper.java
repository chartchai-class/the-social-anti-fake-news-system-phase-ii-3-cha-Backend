package se331.backend.util;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import se331.backend.entity.News;
import se331.backend.entity.NewsDTO;

import java.util.List;

@Mapper
public interface LapMapper {
    LapMapper INSTANCE = Mappers.getMapper(LapMapper.class);

    NewsDTO getNewsDto(News news);
    List<NewsDTO> getNewsDto(List<News> newsList);
}
