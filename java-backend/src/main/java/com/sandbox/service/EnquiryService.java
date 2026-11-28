package com.sandbox.service;

import com.sandbox.dto.EnquiryRequest;
import com.sandbox.model.Enquiry;
import com.sandbox.repository.EnquiryRepository;
import org.springframework.stereotype.Service;

@Service
public class EnquiryService {

    private final EnquiryRepository repository;

    public EnquiryService(EnquiryRepository repository) {
        this.repository = repository;
    }

    public Enquiry create(EnquiryRequest request) {
        Enquiry enquiry = new Enquiry();
        enquiry.setName(clean(request.getName()));
        enquiry.setPhone(clean(request.getPhone()));
        enquiry.setEmail(clean(request.getEmail()).toLowerCase());
        enquiry.setCourse(clean(request.getCourse()));
        enquiry.setCampus(clean(request.getCampus()));
        enquiry.setMessage(clean(request.getMessage()));
        return repository.save(enquiry);
    }

    private String clean(String value) {
        if (value == null) return "";
        return value.replaceAll("[\\p{Cntrl}&&[^\\r\
\\t]]", "").trim();
    }
}
