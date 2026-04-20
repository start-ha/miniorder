package com.sparta.miniorder.order.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor //JSON 직렬화/역직렬화에 기본 생성자 반드시 필요
public class OrderRequest {

    @NotNull(message = "상품 ID는 필수입니다.")
    private Long productId;
}
