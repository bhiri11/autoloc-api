package tn.esprit.autoloc.web.mapper;

import org.mapstruct.MapperConfig;
import org.mapstruct.ReportingPolicy;

/**
 * Configuration commune des mappers MapStruct :
 * - beans Spring (injectables avec @Autowired / constructeur) ;
 * - les associations JPA (véhicules, réservations...) n'existent pas dans les DTO,
 *   elles sont donc ignorées lors du mapping DTO -> entité.
 */
@MapperConfig(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MapperConfiguration {
}
