package com.example.hn_ks24_cntt2_phanthuanthanh_001.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Mã sinh viên không được để trống")
    @Pattern(regexp = "SV\\d{4}", message = "Định dạng mã SV phải là SV + 4 chữ số (VD: SV1234)")
    @Column(name = "student_code", unique = true)
    private String studentCode;

    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 5, max = 100, message = "Họ tên phải từ 5 đến 100 ký tự")
    @Column(name = "full_name")
    private String fullName;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Ngành học là bắt buộc")
    private String major;

    @NotNull(message = "GPA không được để trống")
    @Min(value = 0, message = "GPA thấp nhất là 0.0")
    @Max(value = 10, message = "GPA cao nhất là 10.0")
    private Double gpa;
}