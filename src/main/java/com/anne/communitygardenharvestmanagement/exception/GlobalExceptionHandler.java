package com.anne.communitygardenharvestmanagement.exception;

import com.anne.communitygardenharvestmanagement.dto.respone.ResponeDto;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.exc.MismatchedInputException;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // kiểm tra dữ liệu ở controller
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponeDto> handlerValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> fieldErrors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(ResponeDto.builder()
                .data(Optional.of(fieldErrors)).build());
    }

    // Kiểm tra quantity, date
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ResponeDto> handleInvalidJson(HttpMessageNotReadableException ex) {
        if (ex.getCause() instanceof MismatchedInputException mie && !mie.getPath().isEmpty()) {
            JacksonException.Reference ref = mie.getPath().get(mie.getPath().size() - 1);
            String fieldName = ref.getPropertyName();
            if (fieldName != null) {
                Map<String, String> fieldErrors = new LinkedHashMap<>();
                String errorMsg = (mie.getTargetType() == LocalDate.class)
                        ? "Must follow format dd/MM/yyyy"
                        : "Invalid data type";
                fieldErrors.put(fieldName, errorMsg);
                return ResponseEntity.badRequest().body(
                        ResponeDto.builder()
                                .data(Optional.of(fieldErrors))
                                .message("Invalid data format")
                                .build());
            }
        }
        // Trường hợp JSON sai cú pháp (thiếu dấu ngoặc, dấu phẩy...) hoặc body rỗng
        return ResponseEntity.badRequest().body(
                ResponeDto.builder()
                        .data(Optional.empty())
                        .message("Invalid request body or JSON syntax")
                        .build());
    }

}
