package com.example.btth1.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CartItemCreateDTO {
    @NotBlank(message = "user id can not blank")
    private String userId;
    @NotBlank(message = "product id can not blank")
    private String productId;
    @NotNull(message = "quantity can not null")
    @Min(value = 1, message = "quantity must be greater than 0")
    private Integer quantity;
}
