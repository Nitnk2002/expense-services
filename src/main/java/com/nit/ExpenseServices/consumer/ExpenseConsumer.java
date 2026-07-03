package com.nit.ExpenseServices.consumer;

import com.nit.ExpenseServices.dto.ExpenseDto;
import com.nit.ExpenseServices.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ExpenseConsumer {

    private final ExpenseService expenseService;

    @Autowired
    ExpenseConsumer(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @KafkaListener(topics = "${spring.kafka.topic-json.name}", groupId = "${spring.kafka.consumer.group-id}")
    public void listen(ExpenseDto expenseDto) {
        try{
            //todo make it transactional check if duplicate event (handle idempotency)
            expenseService.createExpense (expenseDto);
        }catch (Exception e){
            System.out.println ("Exception in listening the event");
        }
    }
}
