package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface ClientMapper {

    ClientDTO toDto(Client entity);

    Client toEntity(ClientDTO dto);

    List<ClientDTO> toDtoList(List<Client> entities);

    List<Client> toEntityList(List<ClientDTO> dtos);
}
