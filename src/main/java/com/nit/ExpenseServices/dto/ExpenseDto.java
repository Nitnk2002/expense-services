package com.nit.ExpenseServices.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.*;

import java.sql.Timestamp;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExpenseDto {

    private String externalId;
    @JsonProperty(value = "amount")
    private String amount;
    @JsonProperty(value = "user_id")
    private String userId;
    @JsonProperty(value = "merchant")
    private String merchant;
    @JsonProperty(value = "currency")
    private String currency;
    @JsonProperty(value = "category")
    private String category;
    @JsonProperty(value = "created_at")
    private Timestamp createdAt;

    public ExpenseDto(String json) {
        try{
            ObjectMapper mapper = new ObjectMapper();
            mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
            ExpenseDto expenseDto = mapper.readValue(json, ExpenseDto.class);
            this.externalId = expenseDto.getExternalId();
            this.amount = expenseDto.getAmount();
            this.userId = expenseDto.getUserId();
            this.merchant = expenseDto.getMerchant();
            this.currency = expenseDto.getCurrency();
            this.category = expenseDto.getCategory();
            this.createdAt = expenseDto.getCreatedAt();
        }
        catch (Exception e){
            new RuntimeException ("Error in converting json to ExpenseDto",e);
        }
    }

}
