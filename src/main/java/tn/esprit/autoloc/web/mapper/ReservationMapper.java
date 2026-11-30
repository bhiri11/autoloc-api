package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationDTO;

import java.util.List;

@Mapper(config = MapperConfiguration.class)
public interface ReservationMapper {

    ReservationDTO toDto(Reservation entity);

    Reservation toEntity(ReservationDTO dto);

    List<ReservationDTO> toDtoList(List<Reservation> entities);

    List<Reservation> toEntityList(List<ReservationDTO> dtos);
}
