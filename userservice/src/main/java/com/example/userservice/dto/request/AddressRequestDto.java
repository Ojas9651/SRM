package com.example.userservice.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AddressRequestDto {


    @NotBlank(message = "label can't be blank, fill Work , Home etc")
    @Size(max = 20)
    private String label;

    @NotBlank(message = "House Information cannot be blank , fill house no")
    @Size(max = 100)
    private String houseInfo;

    @Size(max = 100)
    private String area;

    @NotBlank(message = "City cannot be blank")
    @Size(max = 50)
    private String city;

    @NotBlank(message = "State cannot be blank")
    @Size(max = 50)
    private String state;

    @NotBlank(message = "Country cannot be blank")
    @Size(max = 50)
    private String country;

    @NotBlank
    @Size(min = 6, max = 6)
    @Pattern(regexp = "^[1-9][0-9]{5}$", message = "Invalid 6-digit Indian pincode")
    private String pincode;

    @NotBlank(message = "Landmark cannot be blank")
    @Size(max = 100)
    private String landmark;

}
