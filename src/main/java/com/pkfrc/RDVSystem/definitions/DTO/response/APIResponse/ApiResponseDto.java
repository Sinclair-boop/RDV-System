package com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponseDto {
    private MetaDto meta;
    private Object data;
    private Object errors;
    private PaginationDto pagination;
}