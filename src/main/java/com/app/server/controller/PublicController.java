package com.app.server.controller;


import com.app.server.util.notification_service.NotificationRequestDto;
import com.app.server.util.notification_service.NotificationService;
import com.app.server.util.notification_service.NotificationType;
import com.app.server.util.signature_service_producer.CompanyCaProducer;
import com.app.server.util.signature_service_producer.dto.companyCa.request.CreateCompanyCaRequestDto;
import com.app.server.util.signature_service_producer.dto.companyCa.response.CreateCompanyCaResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/public")
public class PublicController {

    private final CompanyCaProducer companyCaProducer;

    @GetMapping
    public ResponseEntity<?> publicApi(){
        return new ResponseEntity<>("ok", HttpStatus.OK);
    }


//    @PostMapping("/company/ca")
//    public CreateCompanyCaResponseDto createCompanyCa(@RequestBody CreateCompanyCaRequestDto req){
//        return companyCaProducer.createCompanyCa(req);
//    }

}
