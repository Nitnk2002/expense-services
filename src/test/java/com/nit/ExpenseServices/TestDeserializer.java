package com.nit.ExpenseServices;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nit.ExpenseServices.dto.ExpenseDto;

public class TestDeserializer {
    public static void main(String[] args) {
        String json = "{\"amount\": \"100\", \"merchant\": \"foo\", \"currency\": \"USD\", \"user_id\": \"123\"}";
        try {
            ObjectMapper mapper = new ObjectMapper();
            ExpenseDto dto = mapper.readValue(json.getBytes(), ExpenseDto.class);
            System.out.println("Parsed user_id: " + dto.getUserId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
