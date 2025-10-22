package com.pc.dto;

import lombok.Data;

@Data
public class CarInfoDTO {
    private Long carId;
    private String brandName;
    private String seriesName;
    private String price;
    private String mileage;
    private String coverImage;
}