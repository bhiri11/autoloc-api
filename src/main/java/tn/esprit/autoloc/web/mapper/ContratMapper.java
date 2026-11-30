package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface ContratMapper {

    ContratDTO toDto(Contrat entity);

    Contrat toEntity(ContratDTO dto);

    List<ContratDTO> toDtoList(List<Contrat> entities);

    List<Contrat> toEntityList(List<ContratDTO> dtos);
}
