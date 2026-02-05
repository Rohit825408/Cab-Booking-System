//package com.substring.cabcurior.cab_curior_backend.entities;
//
//import com.substring.cabcurior.cab_curior_backend.enums.PaymentStatus;
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.time.LocalDate;
//@Setter
//@Getter
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//public class Payment {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String razorpayOrderId;
//
//    private String razorpayPaymentId;
//
//    private Double amount;
//
//    @Enumerated(EnumType.STRING)
//    private PaymentStatus status;
//
//    @ManyToOne
//    private Booking booking;
//
//    private LocalDate createdAt;
//}
