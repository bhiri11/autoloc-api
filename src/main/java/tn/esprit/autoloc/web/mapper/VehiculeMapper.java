package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface VehiculeMapper {

    VehiculeDTO toDto(Vehicule entity);

    Vehicule toEntity(VehiculeDTO dto);

    List<VehiculeDTO> toDtoList(List<Vehicule> entities);

    List<Vehicule> toEntityList(List<VehiculeDTO> dtos);
}
