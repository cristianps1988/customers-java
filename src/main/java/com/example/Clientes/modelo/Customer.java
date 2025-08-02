package com.example.Clientes.modelo;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString ;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Customer {
    private  Integer  customerId;
    private  String   customerName;
    private  String   customerAddress;
    private  String   customerPhone;
    private  String   customerEmail;
    private  String   documentType;
    private  String   documentNumber;
    private LocalDate birthDate;
    private String    customerCity;
    private String    department;
    private String    customerCountry;



}
