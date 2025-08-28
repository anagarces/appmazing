package com.campusdual.appmazing.service;

import com.campusdual.appmazing.api.IDistributorService;
import com.campusdual.appmazing.model.Distributor;
import com.campusdual.appmazing.model.dao.DistributorDao;
import com.campusdual.appmazing.model.dto.DistributorDTO;
import com.campusdual.appmazing.model.dto.dtomapper.DistributorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("DistributorService")
@Lazy
public class DistributorService implements IDistributorService {

    @Autowired
    private DistributorDao distributorDao;

    @Override
    public DistributorDTO queryDistributor(DistributorDTO distributorDTO){

        //convertir a entidad
        Distributor distributor = DistributorMapper.INSTANCE.toEntity(distributorDTO);
        //devuelve un DTO
        return DistributorMapper.INSTANCE.toDTO(distributorDao.getReferenceById(distributor.getId()));
    }

    @Override
    public List<DistributorDTO> queryAllDistributors() {
        return DistributorMapper.INSTANCE.toDTOList(distributorDao.findAll());
    }

    @Override
    public int insertDistributor(DistributorDTO distributorDTO) {
        Distributor distributor = DistributorMapper.INSTANCE.toEntity(distributorDTO);
        distributorDao.saveAndFlush(distributor);

        return distributor.getId();
    }

    @Override
    public int updateDistributor(DistributorDTO distributorDTO) {
        return insertDistributor(distributorDTO);
    }

    @Override
    public int deleteDistributor(DistributorDTO distributorDTO) {
        int id = distributorDTO.getId();
        Distributor distributor = DistributorMapper.INSTANCE.toEntity(distributorDTO);
        distributorDao.delete(distributor);
        return id;
    }

}
