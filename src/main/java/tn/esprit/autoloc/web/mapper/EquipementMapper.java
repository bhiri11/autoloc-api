package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.EquipementDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface EquipementMapper {

    EquipementDTO toDto(Equipement entity);

    Equipement toEntity(EquipementDTO dto);

    List<EquipementDTO> toDtoList(List<Equipement> entities);

    List<Equipement> toEntityList(List<EquipementDTO> dtos);
}
