package com.example.lab6.repositories;

import com.example.lab6.models.ApplicationRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRequestRepository extends JpaRepository <ApplicationRequest, Long>{
}
