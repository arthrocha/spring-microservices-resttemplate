package com.gfg.addressapp.service;

import com.gfg.addressapp.entity.Address;
import com.gfg.addressapp.repository.AddressRepo;
import com.gfg.addressapp.response.AddressResponse;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class AddressService {
  private final AddressRepo addressRepo;
  private final ModelMapper mapper;

  public AddressService(AddressRepo addressRepo, ModelMapper mapper) {
    this.addressRepo = addressRepo;
    this.mapper = mapper;
  }

  public AddressResponse findAddressByEmployeeId(int employeeId) {
    Address address =
        addressRepo
            .findAddressByEmployeeId(employeeId)
            .orElseThrow(() -> new RuntimeException("Address not found for employeeId " + employeeId));
    return mapper.map(address, AddressResponse.class);
  }
}
