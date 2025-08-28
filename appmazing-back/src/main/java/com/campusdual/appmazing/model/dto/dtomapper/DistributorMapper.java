package com.campusdual.appmazing.model.dto.dtomapper;
import com.campusdual.appmazing.model.Distributor;
import com.campusdual.appmazing.model.dto.DistributorDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DistributorMapper {

    DistributorMapper INSTANCE = Mappers.getMapper(DistributorMapper.class);

    DistributorDTO toDTO(Distributor distributor);

    List<DistributorDTO> toDTOList(List<Distributor> distributors);

    Distributor toEntity(DistributorDTO distributorDTO);
}
