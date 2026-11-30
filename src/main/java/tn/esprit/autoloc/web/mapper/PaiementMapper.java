package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface PaiementMapper {

    PaiementDTO toDto(Paiement entity);

    Paiement toEntity(PaiementDTO dto);

    List<PaiementDTO> toDtoList(List<Paiement> entities);

    List<Paiement> toEntityList(List<PaiementDTO> dtos);
}
