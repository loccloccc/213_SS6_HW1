package com.example.ss06hw01.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record TransferRequest(
        @NotNull(message = "ID tai khoan nguon khong duoc de trong")
        @Positive(message = "ID tai khoan nguon phai la so duong")
        Long senderAccountId,

        @NotBlank(message = "So tai khoan nguoi nhan khong duoc de trong")
        @Pattern(
                regexp = "^[0-9]{6,19}$",
                message = "So tai khoan nguoi nhan phai gom tu 6 den 19 chu so"
        )
        String receiverAccountNumber,

        @NotBlank(message = "Ma ngan hang nhan khong duoc de trong")
        @Pattern(
                regexp = "^(VCB|TCB|MB|BIDV|VPB|ACB|TPB|STB|HDB|VIB|SHB|OCB)$",
                message = "Ma ngan hang khong hop le"
        )
        String bankCode,

        @NotNull(message = "So tien chuyen khong duoc de trong")
        @DecimalMin(
                value = "10000",
                inclusive = false,
                message = "So tien chuyen phai lon hon 10.000 VND"
        )
        BigDecimal amount,

        @NotBlank(message = "Noi dung chuyen khoan khong duoc de trong")
        @Size(max = 255, message = "Noi dung chuyen khoan khong duoc vuot qua 255 ky tu")
        String description
) {
}
