package com.gfg.addressapp.controller;

import com.gfg.addressapp.response.AddressResponse;
import com.gfg.addressapp.service.AddressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AddressController {
  private final AddressService addressService;

  public AddressController(AddressService addressService) {
    this.addressService = addressService;
  }

  @GetMapping("/address/{employeeId}")
  public ResponseEntity<AddressResponse> getAddressByEmployeeId(@PathVariable int employeeId) {
    return ResponseEntity.ok(addressService.findAddressByEmployeeId(employeeId));
  }
}
