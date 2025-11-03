package com.example.lab6.models;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userName;
    private String commentary;
    private String phone;
    private boolean handled = false;
    @ManyToOne
    @JoinColumn(name = "course_id")
    @JsonBackReference(value = "course-request")
    private Course course;
    @ManyToOne
    @JoinColumn(name = "operator_id")
    @JsonBackReference(value = "operator-request")
    private Operator operator;
}
