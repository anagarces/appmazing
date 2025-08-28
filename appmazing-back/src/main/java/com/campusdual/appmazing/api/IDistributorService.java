package com.campusdual.appmazing.api;

import com.campusdual.appmazing.model.Distributor;
import com.campusdual.appmazing.model.dto.DistributorDTO;

import java.util.List;

public interface IDistributorService {

    //CRUD Operations

    DistributorDTO queryDistributor(DistributorDTO distributorDTO);

    List<DistributorDTO> queryAllDistributors();

    int insertDistributor (DistributorDTO distributorDTO);

    int updateDistributor (DistributorDTO distributorDTO);

    int deleteDistributor (DistributorDTO distributorDTO);
}
