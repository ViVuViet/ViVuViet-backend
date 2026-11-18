package com.example.Vi_vu_Viet.dto.Response.Trip;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DriverTripDetailResponse extends DriverTripResponse {
    @Schema(description = "Tổng giá đã lưu của các vé xác nhận, đơn vị VND")
    long expectedRevenue;

    @Schema(description = "Quãng đường của tuyến, đơn vị km")
    BigDecimal distanceKm;

    @Schema(description = "Thời lượng dự kiến theo lịch của chuyến, đơn vị phút")
    Long durationMinutes;

    @Schema(description = "Tỉnh hoặc thành phố xuất phát")
    String originProvince;

    @Schema(description = "Tỉnh hoặc thành phố kết thúc")
    String destinationProvince;
}
