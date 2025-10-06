package com.gfg.addressapp.repository;

import com.gfg.addressapp.entity.Address;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo extends JpaRepository<Address, Integer> {

  @Query(
      nativeQuery = true,
      value = "SELECT ea.id, ea.city, ea.state, ea.employee_id "
          + "FROM gfgmicroservicesdemo.address ea "
          + "JOIN gfgmicroservicesdemo.employee e ON e.id = ea.employee_id "
          + "WHERE ea.employee_id = :employeeId")
  Optional<Address> findAddressByEmployeeId(@Param("employeeId") int employeeId);
}
