package com.practice.plotservice.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlotDTO {

    @NotBlank(message = "Area cannot be empty.")
    @Size(min = 2, max = 30, message = "Area must be between range 3 to 50 chars")
    private String area;

    @NotBlank(message = "Colony Name cannot be empty.")
    @Size(min = 2, max = 100, message = "Colony Name size must be between range 2 to 100 chars")
    private String colonyName;

    @NotBlank(message = "City Name cannot be empty.")
    @Size(min = 2, max = 100, message = "City Name size must be between range 2 to 100 chars")
    private String cityName;

    @Min(value = 100000, message = "Pincode must be exactly 6 digits")
    @Max(value = 999999, message = "Pincode must be exactly 6 digits")
    private int pincode;

    @NotBlank(message = "Employee ID cannot be empty")
    private String employeeID;

}
