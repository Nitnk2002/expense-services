package com.nit.ExpenseServices.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nit.ExpenseServices.dto.ExpenseDto;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class ExpenseDeserializer implements Deserializer {
    @Override
    public Object deserialize(String arg0, byte[] arg1) {
        ObjectMapper mapper = new ObjectMapper();
        ExpenseDto dto = null;
        try{
            dto = mapper.readValue(arg1, ExpenseDto.class);
        }catch(Exception e){
            e.printStackTrace();
        }
        return dto;
    }

    @Override
    public void configure(Map configs, boolean isKey) {
    }

    @Override
    public void close() {
    }
}
