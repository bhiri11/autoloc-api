package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface EmployeMapper {

    EmployeDTO toDto(Employe entity);

    Employe toEntity(EmployeDTO dto);

    List<EmployeDTO> toDtoList(List<Employe> entities);

    List<Employe> toEntityList(List<EmployeDTO> dtos);
}
