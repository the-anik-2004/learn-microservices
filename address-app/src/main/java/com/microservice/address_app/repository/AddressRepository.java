package com.microservice.address_app.repository;

import com.microservice.address_app.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address,Integer> {

    @Query(
            nativeQuery = true,
            value = """
                        SELECT ea.id, ea.lane_1, ea.lane_2, ea.state, ea.zip, ea.employee_id
                        FROM addresses ea
                        JOIN employees e ON e.id = ea.employee_id
                        WHERE ea.employee_id = :employeeId
                        """
    )
    Optional<Address> findAddressByEmployeeId(@Param("employeeId") int employeeId);

}
