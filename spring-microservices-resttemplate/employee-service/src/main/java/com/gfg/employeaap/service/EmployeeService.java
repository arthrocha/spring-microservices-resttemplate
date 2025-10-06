package com.gfg.employeaap.service;

import com.gfg.employeaap.entity.Employee;
import com.gfg.employeaap.repository.EmployeeRepo;
import com.gfg.employeaap.response.AddressResponse;
import com.gfg.employeaap.response.EmployeeResponse;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class EmployeeService {
  private final EmployeeRepo employeeRepo;
  private final ModelMapper mapper;
  private final RestTemplate restTemplate;

  public EmployeeService(EmployeeRepo employeeRepo, ModelMapper mapper, RestTemplate restTemplate) {
    this.employeeRepo = employeeRepo;
    this.mapper = mapper;
    this.restTemplate = restTemplate;
  }

  public EmployeeResponse getEmployeeById(int id) {
    Employee employee =
        employeeRepo
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found: " + id));

    EmployeeResponse employeeResponse = mapper.map(employee, EmployeeResponse.class);

    AddressResponse addressResponse =
        restTemplate.getForObject(
            "http://localhost:8081/address-service/address/{id}",
            AddressResponse.class,
            employee.getId());

    employeeResponse.setAddressResponse(addressResponse);
    return employeeResponse;
  }
}
