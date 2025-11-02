package com.JobFindingPlatform.Controller;


import com.JobFindingPlatform.DTO.EmailRequestDTO;
import com.JobFindingPlatform.Service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.util.Base64;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
//public class EmailController {


//    @Autowired
//    private EmailService emailService;
//
//    @PostMapping("/send")
//    public ResponseEntity<String> sendEmail(@RequestBody EmailRequestDTO dto) {
//        emailService.sendEmail(dto);
//        return ResponseEntity.ok("Email sent successfully");
//    }
//
//
//
////    @PostMapping("/send-invoice")
////    public  ResponseEntity<String>sendInvoice(@RequestParam String to
////                                              ,@RequestParam String subject
////                                              ,@RequestParam String body
////                                              ,@RequestParam String filePath){
////       emailService.sendEmail(new EmailRequestDTO(to,subject,body),new File(filePath));
////       return ResponseEntity.ok("Invoice Email sent Succesccfully");
////
////    }
//
//    @PostMapping("/send-invoice")
//    public String sendInvoice(@RequestBody Map<String ,String> payload){
//        String  to=payload.get("to");
//        String subject=payload.get("subject");
//        String body=payload.get("body");
//        String pdfBase64 = payload.get("pdfBytes");
//
//        byte[] pdfBytes = Base64.getDecoder().decode(pdfBase64);
//
//        EmailRequestDTO request= new EmailRequestDTO(to,subject,body,pdfBytes);
//        emailService.sendEmail(request,pdfBytes);
//
//        return "Invoice Email sent Successfully";
//    }
//
//    @PostMapping("/send-invoice")
//      public  ResponseEntity<String>sendInvoice(@RequestParam String to
//                                              ,@RequestParam String subject
//                                              ,@RequestParam String body
//                                              ,@RequestParam String filePath){
//       emailService.sendEmail(new EmailRequestDTO(to,subject,body,pdfBytes),new File(filePath));
//       return ResponseEntity.ok("Invoice  sent Succesccfully");
//
//    }
//
//
//}


public class EmailController {

    @Autowired
    private EmailService emailService;

    // Normal Email without attachment
    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequestDTO dto) {
        emailService.sendEmail(dto);
        return ResponseEntity.ok("Email sent successfully");
    }

    // Email with PDF (base64 encoded)
    @PostMapping("/send-invoice")
    public ResponseEntity<String> sendInvoice(@RequestBody Map<String, String> payload) {
        String to = payload.get("to");
        String subject = payload.get("subject");
        String body = payload.get("body");
        String pdfBase64 = payload.get("pdfBytes");

        byte[] pdfBytes = Base64.getDecoder().decode(pdfBase64);

        EmailRequestDTO request = new EmailRequestDTO(to, subject, body, pdfBytes);
        emailService.sendEmail(request);

        return ResponseEntity.ok("Invoice Email sent Successfully");
    }
}
