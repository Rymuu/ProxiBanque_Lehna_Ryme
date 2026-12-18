package fr.proxibanque.mapper;

import fr.proxibanque.dto.ClientCreateDto;
import fr.proxibanque.dto.ClientDto;
import fr.proxibanque.dto.ClientUpdateDto;
import fr.proxibanque.entity.Client;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(source = "conseiller.id", target = "conseillerId")
    ClientDto toDto(Client client);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "conseiller", ignore = true)
    @Mapping(target = "compteCourant", ignore = true)
    @Mapping(target = "compteEpargne", ignore = true)
    @Mapping(target = "cartes", ignore = true)
    Client toEntity(ClientCreateDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "type", ignore = true)
    @Mapping(target = "conseiller", ignore = true)
    @Mapping(target = "compteCourant", ignore = true)
    @Mapping(target = "compteEpargne", ignore = true)
    @Mapping(target = "cartes", ignore = true)
    void updateEntity(@MappingTarget Client target, ClientUpdateDto dto);
}
