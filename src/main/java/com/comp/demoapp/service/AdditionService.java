package com.comp.demoapp.service;

import com.comp.demoapp.pojo.AdditionRequest;
import com.comp.demoapp.pojo.AdditionResponse;

public interface AdditionService {
	AdditionResponse add(AdditionRequest req);
}
