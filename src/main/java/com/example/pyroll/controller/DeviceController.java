package com.example.pyroll.controller;

import com.example.pyroll.dto.DeviceRequestDTO;
import com.example.pyroll.dto.DeviceResponseDTO;
import com.example.pyroll.model.Device;
import com.example.pyroll.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/devices")  //http://localhost:8080/devices/add-me
public class DeviceController {

    @Autowired
    private DeviceService service; //DI

    @GetMapping("/get-me")  //http://localhost:8080/devices/get-me
    public List<Device> getAll() {
        return service.getAllDevices();
    }

//    public Device getOne()
//    {
//
//    }

    @PostMapping("/add-me")
    public String create(@RequestBody DeviceRequestDTO deviceRequestDTO) { //json --> Dto class object
        service.addDevice(deviceRequestDTO); //pass DTO obj to the service layer
        return "Device added!";
    }

    @DeleteMapping("/delete-me")
    public String del() {
        service.deleteMe();
        return "the record has been deleted successfully";
    }


}
