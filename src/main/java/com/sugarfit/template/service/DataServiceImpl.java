package com.sugarfit.template.service;

import lombok.RequiredArgsConstructor;
import com.sugarfit.template.model.DataRequest;
import com.sugarfit.template.model.DataResponse;
import org.springframework.stereotype.Service;
import com.sugarfit.template.util.RequestIdGenerator;

@Service
@RequiredArgsConstructor
public class DataServiceImpl implements DataService{
    @Override
    public DataResponse example(DataRequest dataRequest) {
        String requestId = RequestIdGenerator.generate();
        return new DataResponse("SUCCESS", requestId);
    }
}
