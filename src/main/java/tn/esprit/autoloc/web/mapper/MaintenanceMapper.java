package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface MaintenanceMapper {

    MaintenanceDTO toDto(Maintenance entity);

    Maintenance toEntity(MaintenanceDTO dto);

    List<MaintenanceDTO> toDtoList(List<Maintenance> entities);

    List<Maintenance> toEntityList(List<MaintenanceDTO> dtos);
}
