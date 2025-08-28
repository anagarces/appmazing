package com.campusdual.appmazing.controller;


import com.campusdual.appmazing.api.IDistributorService;
import com.campusdual.appmazing.model.Product;
import com.campusdual.appmazing.model.dto.DistributorDTO;
import com.campusdual.appmazing.model.dto.ProductDTO;
import com.campusdual.appmazing.model.dto.dtomapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/distributors")
public class DistributorController {

    @Autowired
    private IDistributorService distributorService;

    @GetMapping
    public String testController(){
        return "Distributors controller works!";
    }

    @PostMapping
    public String testControllerPost(@RequestBody String name){
        return "Distributors controller POST works! " + name;
    }

    @GetMapping(value = "/testMethod")
    public String testControllerMethod(){
        return  "Distributors controller with sub-route works!";
    }

    @PostMapping(value = "/get")
    public DistributorDTO queryDistributor(@RequestBody DistributorDTO distributorDTO){
        return  distributorService.queryDistributor(distributorDTO);
    }

    @GetMapping(value = "/getAll")
    public List<DistributorDTO> queryAllDistributors() {
        return distributorService.queryAllDistributors();
    }

    @PostMapping(value = "/add")
     public  int addDistributor(@RequestBody DistributorDTO distributorDTO){
        return distributorService.insertDistributor(distributorDTO);
    }

    @PutMapping(value = "/update")
    public int updateDistributor(@RequestBody DistributorDTO distributorDTO){
        return distributorService.updateDistributor(distributorDTO);
    }

    @DeleteMapping(value = "/delete")
    public int deleteProduct(@RequestBody DistributorDTO distributorDTO){
        return distributorService.deleteDistributor(distributorDTO);
    }


}
