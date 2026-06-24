package com.chitkara.bfhl.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.chitkara.bfhl.dto.RequestDTO;
import com.chitkara.bfhl.dto.ResponseDTO;
import com.chitkara.bfhl.service.BfhlService;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final BfhlService service;

    public BfhlController(BfhlService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> process(
            @RequestBody RequestDTO request) {

        return ResponseEntity.ok(
                service.processData(request));
    }
}