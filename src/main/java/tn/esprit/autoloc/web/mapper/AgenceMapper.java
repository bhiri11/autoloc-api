package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface AgenceMapper {

    AgenceDTO toDto(Agence entity);

    Agence toEntity(AgenceDTO dto);

    List<AgenceDTO> toDtoList(List<Agence> entities);

    List<Agence> toEntityList(List<AgenceDTO> dtos);
}
