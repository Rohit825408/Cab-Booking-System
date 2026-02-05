//package com.substring.cabcurior.cab_curior_backend.services.impl;
//
//import com.fasterxml.jackson.databind.util.JSONPObject;
//import com.substring.cabcurior.cab_curior_backend.dtos.CreatePaymentResponseDto;
//import com.substring.cabcurior.cab_curior_backend.dtos.VerifyPaymentRequestDto;
//import com.substring.cabcurior.cab_curior_backend.entities.Booking;
//import com.substring.cabcurior.cab_curior_backend.entities.Payment;
//import com.substring.cabcurior.cab_curior_backend.enums.BookingStatus;
//import com.substring.cabcurior.cab_curior_backend.repositories.BookingRepository;
//import com.substring.cabcurior.cab_curior_backend.repositories.PaymentRepository;
//import com.substring.cabcurior.cab_curior_backend.services.PaymentService;
//import jakarta.persistence.criteria.Order;
//import lombok.AllArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//@Service
//@AllArgsConstructor
//public class PaymentServiceImpl implements PaymentService {
//
//    @Value("${razorpay.key.id}")
//    private String keyId;
//
//    @Value("${razorpay.key.secret}")
//    private String keySecret;
//
//    private final BookingRepository bookingRepository;
//    private final PaymentRepository paymentRepository;
//    @Override
//    public CreatePaymentResponseDto createOrder(Long bookingId) {
//
//        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()-> new RuntimeException("Booking not found"));
//
//        if (booking.getStatus() != BookingStatus.PENDING_PAYMENT){
//            throw new RuntimeException("Invalid booking state");
//
//        }
//        try{
//            RazorpayClient client = new RazorpayClient(keyId ,keySecret);
//            JSONPObject options = new JSONPObject();
//            options.put("amount", booking.getBookingPrice()*100);
//            options.put("currency", "INR");
//            options.put("receipt", "booking" +booking.getId());
//
//            Order order = client.orders.create(options);
//
//            Payment payment = Payment.builder()
//                    .booking(booking)
//                    .razorpayOrderId(order.get("id"))
//                    .build();
//
//        }
//
//        return null;
//    }
//
//    @Override
//    public void verifyPayment(VerifyPaymentRequestDto request) {
//
//    }
//}
