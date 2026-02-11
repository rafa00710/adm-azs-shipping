package com.adm_azs_shipping.AZShip.dto;

import java.util.Map;

public record FreightResponseDTO(Long id,
                                 String customerName,
                                 String customerEmail,
                                 Map<String, Object> dados, java.time.LocalDateTime createdAt) {
}
