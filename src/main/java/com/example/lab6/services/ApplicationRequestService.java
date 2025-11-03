package com.example.lab6.services;

import com.example.lab6.models.ApplicationRequest;
import com.example.lab6.repositories.ApplicationRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ApplicationRequestService {
    private final ApplicationRequestRepository requestRepository;

    public List<ApplicationRequest> getRequests() {
        return requestRepository.findAll();
    }

    public ApplicationRequest getRequest(Long id) {
        return requestRepository.findById(id).orElse(null);
    }

    public ApplicationRequest addRequest(ApplicationRequest request) {
        return requestRepository.save(request);
    }

    public ApplicationRequest updateRequest(Long id, ApplicationRequest request) {
        ApplicationRequest existing = getRequest(id);
        if (Objects.isNull(existing)) {
            return null;
        }
        request.setId(id);
        return requestRepository.save(request);
    }

    public boolean deleteRequest(Long id) {
        ApplicationRequest existing = getRequest(id);
        if (Objects.isNull(existing)) {
            return false;
        }
        requestRepository.deleteById(id);
        return true;
    }
}
