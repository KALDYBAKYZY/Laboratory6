package com.example.lab6.controllers;

import com.example.lab6.models.ApplicationRequest;
import com.example.lab6.models.Operator;
import com.example.lab6.services.OperatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/operators")
public class OperatorController {
    private final OperatorService operatorService;

    @GetMapping
    public ResponseEntity<?> getOperators(){
        List<Operator> operators = operatorService.getOperators();
        if(operators.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return ResponseEntity.ok(operators);
        }
    }

    @PostMapping
    public ResponseEntity<?> addOperator(@RequestBody Operator operator){
        Operator newOperator = operatorService.addOperator(operator);
        return new ResponseEntity<>(newOperator, HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}/assign/{requestId}")
    public ResponseEntity<?> assignOperator(@PathVariable Long id, @PathVariable Long requestId){
        ApplicationRequest request = operatorService.assignOperator(id, requestId);
        if(Objects.isNull(request)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            return ResponseEntity.ok(request);
        }
    }

}
