package com.comp.demoapp.service;

import org.springframework.stereotype.Service;

import com.comp.demoapp.pojo.AdditionRequest;
import com.comp.demoapp.pojo.AdditionResponse;

@Service
public class AdditionServiceImpl implements AdditionService {
    @Override
    public AdditionResponse add(AdditionRequest req) {
        return new AdditionResponse(req.getNum1() + req.getNum2());
    }
}
