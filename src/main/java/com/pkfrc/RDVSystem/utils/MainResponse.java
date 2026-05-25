package com.pkfrc.RDVSystem.utils;

import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.ApiResponseDto;
import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.MetaDto;
import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.PaginationDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class MainResponse {

    public static ResponseEntity<ApiResponseDto> responseCreated(Object obj) {

        MetaDto metaDto= MetaDto.builder()
                .statusCode(HttpStatus.CREATED.value())
                .message(HttpStatus.Series.SUCCESSFUL.toString())
                .statusDescription(HttpStatus.CREATED.getReasonPhrase())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(obj)
                .pagination(new PaginationDto(1,1))
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto,HttpStatus.CREATED);
    }

    public static ResponseEntity<ApiResponseDto> responseCreated(Object obj, String message) {

        MetaDto metaDto= MetaDto.builder()
                .statusCode(HttpStatus.CREATED.value())
                .message(message)
                .statusDescription(HttpStatus.CREATED.name())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(obj)
                .pagination(new PaginationDto(1,1))
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto,HttpStatus.CREATED);
    }

    public static ResponseEntity<ApiResponseDto> responseOk(Object obj) {

        MetaDto metaDto= MetaDto.builder()
                .statusCode(HttpStatus.OK.value())
                .message(HttpStatus.Series.SUCCESSFUL.toString())
                .statusDescription(HttpStatus.OK.name())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(obj)
                .pagination(new PaginationDto(1,1))
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }

    public static ResponseEntity<ApiResponseDto> responseOk(Object obj, int total, int page) {

        MetaDto metaDto= MetaDto.builder()
                .statusCode(HttpStatus.OK.value())
                .message(HttpStatus.Series.SUCCESSFUL.toString())
                .statusDescription(HttpStatus.OK.name())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(obj)
                .pagination(new PaginationDto(total,page))
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }

    public static ResponseEntity<ApiResponseDto> responseOk(Object obj, String message) {

        MetaDto metaDto= MetaDto.builder()
                .statusCode(HttpStatus.OK.value())
                .message(message)
                .statusDescription(HttpStatus.OK.name())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(obj)
                .pagination(new PaginationDto(1,1))
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto,HttpStatus.OK);
    }

    public static ResponseEntity<ApiResponseDto> responseNotFound(String message) {

        MetaDto metaDto=MetaDto.builder()
                .statusCode(HttpStatus.NOT_FOUND.value())
                .message(message)
                .statusDescription(HttpStatus.NOT_FOUND.name())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(null)
                .pagination(new PaginationDto(1,1))
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto,HttpStatus.NOT_FOUND);
    }

    public static ResponseEntity<ApiResponseDto> responseConfict(String message) {

        MetaDto metaDto=MetaDto.builder()
                .statusCode(HttpStatus.CONFLICT.value())
                .message(message)
                .statusDescription(HttpStatus.CONFLICT.name())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(null)
                .pagination(new PaginationDto(1,1))
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto, HttpStatus.CONFLICT);
    }
    public static ResponseEntity<ApiResponseDto> responseBadRequest(String errors) {

        MetaDto metaDto=MetaDto.builder()
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .message(errors)
                .statusDescription(HttpStatus.BAD_REQUEST.name())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(null)
                .pagination(new PaginationDto(1,1))
                .errors(errors)
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    public static ResponseEntity<ApiResponseDto> responseUnAuthorized(String errors) {

        MetaDto metaDto=MetaDto.builder()
                .statusCode(HttpStatus.UNAUTHORIZED.value())
                .message(errors)
                .statusDescription(HttpStatus.UNAUTHORIZED.name())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(null)
                .pagination(new PaginationDto(1,1))
                .errors(errors)
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public static ResponseEntity<ApiResponseDto> responseInternalServerError(String errors) {

        MetaDto metaDto=MetaDto.builder()
                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message(errors)
                .statusDescription(HttpStatus.INTERNAL_SERVER_ERROR.name())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(null)
                .pagination(new PaginationDto(1,1))
                .errors(errors)
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    public static ResponseEntity<ApiResponseDto> responseInternalServerError() {

        MetaDto metaDto=MetaDto.builder()
                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .statusDescription(HttpStatus.INTERNAL_SERVER_ERROR.name())
                .build();

        ApiResponseDto responseDto = ApiResponseDto.builder()
                .data(null)
                .pagination(new PaginationDto(1,1))
                .errors(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .meta(metaDto)
                .build();

        return new ResponseEntity<>(responseDto,HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
