package com.example.lab6.services;

import com.example.lab6.models.ApplicationRequest;
import com.example.lab6.models.Operator;
import com.example.lab6.repositories.ApplicationRequestRepository;
import com.example.lab6.repositories.OperatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class OperatorService {
    private final OperatorRepository operatorRepository;
    private final ApplicationRequestRepository applicationRequestRepository;

    public List<Operator> getOperators() {
        return operatorRepository.findAll();
    }

    public Operator addOperator(Operator operator) {
        return operatorRepository.save(operator);
    }

    public ApplicationRequest assignOperator(Long id, Long requestId) {
        Operator operator = operatorRepository.findById(id).orElse(null);
        if (Objects.isNull(operator)) {
            return null;
        }

        ApplicationRequest request = applicationRequestRepository.findById(requestId).orElse(null);
        if (Objects.isNull(request)) {
            return null;
        }

        if (!request.getOperators().contains(operator)) {
            request.getOperators().add(operator);
            operator.getRequests().add(request);
        }

        applicationRequestRepository.save(request);
        return request;
    }
}
