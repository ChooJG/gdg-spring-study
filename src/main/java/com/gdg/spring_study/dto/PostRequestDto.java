package com.gdg.spring_study.dto;

import jakarta.validation.constraints.NotBlank;

public record PostRequestDto(
	@NotBlank(message = "제목은 빈칸이 아니어야 합니다")
	String title,
	String content,
	String author
) {
}