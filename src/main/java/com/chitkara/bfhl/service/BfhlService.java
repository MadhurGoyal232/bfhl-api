package com.chitkara.bfhl.service;

import com.chitkara.bfhl.dto.RequestDTO;
import com.chitkara.bfhl.dto.ResponseDTO;

public interface BfhlService {

    ResponseDTO processData(RequestDTO request);
}