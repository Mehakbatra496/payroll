package com.example.pyroll.service;


import com.example.pyroll.dto.DeviceResponseDTO;
import com.example.pyroll.dto.DeviceRequestDTO;
import com.example.pyroll.model.Device;
import com.example.pyroll.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceService {

    @Autowired
    private DeviceRepository repo;

    public List<Device> getAllDevices() {
        return repo.findAll();
//        List<DeviceResponseDTO> deviceResponseDtoList= new ArrayList<>();
//
//        DeviceResponseDTO deviceResponseDTO = new DeviceResponseDTO();
//            for(Device device: deviceList)
//            {
//               deviceResponseDTO.setName(device.getName());
//               deviceResponseDTO.setType(device.getType());
//               deviceResponseDTO.setColor(device.getColor());
//                deviceResponseDtoList.add(deviceResponseDTO);
//
//            }

    }

    public String addDevice(DeviceRequestDTO deviceRequestDTO) {

        Device device= new Device();
        device.setName(deviceRequestDTO.getName()); //set name to the original entity
        device.setColor(deviceRequestDTO.getColor());
        device.setPrice(deviceRequestDTO.getPrice());

        device.setType("LATEST"); //type manually set in original entity

        repo.save(device);

        return "Device saved successfully";
    }

    public void deleteMe()
    {
         repo.deleteById(1);

    }
}
