package com.example.phone.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.phone.entity.Registration;

public interface RegistrationRepository extends JpaRepository<Registration,Long>{
 boolean existsByPhone(String phone);
}
