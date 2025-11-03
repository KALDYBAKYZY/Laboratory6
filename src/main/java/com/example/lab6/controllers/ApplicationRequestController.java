package com.example.lab6.controllers;
import com.example.lab6.models.ApplicationRequest;
import com.example.lab6.services.ApplicationRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Objects;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/requests")
public class ApplicationRequestController {
    private final ApplicationRequestService applicationRequestService;
    @GetMapping
    public ResponseEntity<?> getRequests(){
        List<ApplicationRequest> requests = applicationRequestService.getRequests();
        if(requests.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return ResponseEntity.ok(requests);
        }
    }
    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getRequest(@PathVariable Long id){
        ApplicationRequest request = applicationRequestService.getRequest(id);
        if(Objects.isNull(request)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            return ResponseEntity.ok(request);
        }
    }
    @PostMapping
    public ResponseEntity<?> addRequest(@RequestBody ApplicationRequest request){
        ApplicationRequest req = applicationRequestService.addRequest(request);
        return new ResponseEntity<>(req, HttpStatus.CREATED);
    }
    @PutMapping(value = "/{id")
    public ResponseEntity<?> updateRequest(@PathVariable Long id, @RequestBody ApplicationRequest request){
        ApplicationRequest req = applicationRequestService.updateRequest(id,request);
        if(Objects.isNull(req)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            return ResponseEntity.ok(req);
        }
    }
}
//    @DeleteMapping(value = "/{id}")
//    public ResponseEntity<?> deleteRequest(@PathVariable Long id){
//        boolean isDeleted = applicationRequestService.deleteRequest(id);
//        if(isDeleted){
//            return new ResponseEntity<>(HttpStatus.OK);
//        }else{
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//    }
//}
