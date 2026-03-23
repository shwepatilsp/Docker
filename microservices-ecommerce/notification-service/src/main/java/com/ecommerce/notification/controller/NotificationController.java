package com.ecommerce.notification.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    @PostMapping("/send-order-confirmation")
    public ResponseEntity<Map<String, String>> sendOrderConfirmation(
            @RequestParam Long orderId,
            @RequestParam Long userId,
            @RequestParam String productName,
            @RequestParam Integer quantity,
            @RequestParam Double totalPrice) {
        
        try {
            Map<String, String> notification = new HashMap<>();
            notification.put("message", "Order confirmation email sent successfully");
            notification.put("orderId", orderId.toString());
            notification.put("userId", userId.toString());
            notification.put("productName", productName);
            notification.put("quantity", quantity.toString());
            notification.put("totalPrice", totalPrice.toString());
            
            // Simulate email sending
            System.out.println("📧 Email sent: Order #" + orderId + " for User #" + userId);
            
            return new ResponseEntity<>(notification, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/send-shipment-notification")
    public ResponseEntity<Map<String, String>> sendShipmentNotification(
            @RequestParam Long orderId,
            @RequestParam String trackingNumber) {
        
        try {
            Map<String, String> notification = new HashMap<>();
            notification.put("message", "Shipment notification sent successfully");
            notification.put("orderId", orderId.toString());
            notification.put("trackingNumber", trackingNumber);
            
            // Simulate notification sending
            System.out.println("📦 Shipment notification: Order #" + orderId + " with tracking #" + trackingNumber);
            
            return new ResponseEntity<>(notification, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return new ResponseEntity<>("Notification Service is running", HttpStatus.OK);
    }
}