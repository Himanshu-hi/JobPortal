package com.JobFindingPlatform.Service;


import com.JobFindingPlatform.DTO.PaymentRequestDTO;
import com.JobFindingPlatform.DTO.PaymentResponseDTO;
import com.JobFindingPlatform.Entity.Payment;
import com.JobFindingPlatform.Enum.PaymentStatus;
import com.JobFindingPlatform.Repository.PaymentRepository;
import jakarta.validation.Payload;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;


import java.time.LocalDateTime;
import java.util.Base64;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepo;

    @Autowired
    private InvoiceService invoiceService;


    public PaymentResponseDTO processPayment(PaymentRequestDTO dto) {
        Payment pay = new Payment();
        pay.setUserId(dto.getUserId());
        pay.setPlanId(dto.getPlanId());
        pay.setAmount(dto.getAmount());
        pay.setPaymentStatus(PaymentStatus.SUCCESS);
        pay.setTransactionId(UUID.randomUUID().toString());
        pay.setTimeStamp(LocalDateTime.now());

        paymentRepo.save(pay);

        byte[] pdfBytes=invoiceService.generateInvoice(pay);

        MultiValueMap<String,Object> payload =new LinkedMultiValueMap<>();
        payload.add("to","himanshuvishwa001@gmail.com");
        payload.add("subject","Your ZIDIOConnect Invoice");
        payload.add("body","Dear user \n\nThanks for your payment,Please find your invoice");
        payload.add("pdfBytes", Base64.getDecoder().decode(pdfBytes));

        HttpHeaders headers =new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<MultiValueMap<String,Object>> responseEntity =new HttpEntity<>(payload,headers);

        RestTemplate restTemplate=new RestTemplate();
        restTemplate.postForObject(
                "http://localhost/api/notify/send-invoice",
                responseEntity,
                String.class
        );



        PaymentResponseDTO response = new PaymentResponseDTO();
        response.setTransactionId(pay.getTransactionId());
        response.setPaymentStatus(pay.getPaymentStatus());
        response.setAmount(pay.getAmount());
        return response;
    }

}



