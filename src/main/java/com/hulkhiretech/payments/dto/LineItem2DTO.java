package com.hulkhiretech.payments.dto;

import lombok.Data;

@Data
public class LineItem2DTO {
         
	 private int quantity;
	 private String currency;
	 private String productName;
	 private int unitAmount;
	 
}
