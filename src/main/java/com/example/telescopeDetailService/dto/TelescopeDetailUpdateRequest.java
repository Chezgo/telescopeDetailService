package com.example.telescopeDetailService.dto;

import jakarta.validation.constraints.*;

public record TelescopeDetailUpdateRequest (
        @NotNull(message = "Имя не должно быть null")
        @Size(min = 3,max = 50, message = "Имя должно быть от 3 до 50 символов")
        String name,

        @NotNull(message = "Идентификатор типа детали не должен быть null")
        @Positive(message = "Идентификатор типа детали должен быть положительным")
        Long idTypeDetail,

        @NotNull(message = "Описание не должно быть null")
        @Size(min = 3,max = 255, message = "Описание должно быть от 3 до 255 символов")
        String description
){}
