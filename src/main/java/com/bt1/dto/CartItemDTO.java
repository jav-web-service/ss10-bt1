package com.bt1.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemDTO {

    @NotBlank(message = "userId không được để trống")
    private String userId;

    @NotBlank(message = "productId không được để trống")
    private String productId;

    @NotNull(message = "quantity không được null")
    @Min(value = 1, message = "quantity phải lớn hơn 0")
    private Integer quantity;
}

