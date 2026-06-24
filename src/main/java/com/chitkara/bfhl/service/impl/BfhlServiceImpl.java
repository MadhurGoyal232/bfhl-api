package com.chitkara.bfhl.service.impl;

import org.springframework.stereotype.Service;

import com.chitkara.bfhl.dto.RequestDTO;
import com.chitkara.bfhl.dto.ResponseDTO;
import com.chitkara.bfhl.service.BfhlService;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDTO processData(RequestDTO request) {

    ResponseDTO response = new ResponseDTO();

    response.setIs_success(true);
    response.setUser_id("madhur_goyal_23042002");
    response.setEmail("madhur1377.be20@chitkara.edu.in");
    response.setRoll_number("2010991377");

    return response;
    }
}