package com.fullstack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Range;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "CUSTOMER")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long custId;

    @Size(min = 2, message = "Customer Name should be atleast 2 characters")
    private String custName;

    @NotBlank(message = "Address should not be blank")
    private String custAddress;

    @Range(min = 1000000000, max = 9999999999L, message = "Customer Contact Number must be 10 Digit")
    private long custContactNumber;

    private LocalDate custDOB;

    @Email(message = "Email ID must be valid")
    private String custEmailId;

    @Size(min = 4, message = "Password should be atleast 4 characters")
    private String custPassword;

    private long productId;

    private long orderId;


}
