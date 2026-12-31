//    package com.example.customermanagement.exception;
//
//    import jakarta.servlet.http.HttpServletRequest;
//    import java.time.Instant;
//    import java.util.Map;
//    import org.springframework.http.HttpStatus;
//    import org.springframework.http.ResponseEntity;
//    import org.springframework.http.converter.HttpMessageNotReadableException;
//    import org.springframework.web.bind.annotation.ExceptionHandler;
//    import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//    @RestControllerAdvice
//    public class GlobalExceptionHandler {
//
//        @ExceptionHandler(CustomerNotFoundException.class)
//        public ResponseEntity<ApiError> handleNotFound(
//                CustomerNotFoundException ex,
//                HttpServletRequest request
//        ) {
//            return buildError(HttpStatus.NOT_FOUND, ex.getMessage(), request);
//        }
//
//        @ExceptionHandler(DuplicateEmailException.class)
//        public ResponseEntity<ApiError> handleDuplicateEmail(
//                DuplicateEmailException ex,
//                HttpServletRequest request
//        ) {
//            return buildError(HttpStatus.CONFLICT, ex.getMessage(), request);
//        }
//
//        @ExceptionHandler(HttpMessageNotReadableException.class)
//        public ResponseEntity<ApiError> handleUnreadableJson(HttpServletRequest request) {
//            return buildError(HttpStatus.BAD_REQUEST, "Malformed JSON request body", request);
//        }
//
//        private ResponseEntity<ApiError> buildError(
//                HttpStatus status,
//                String message,
//                HttpServletRequest request
//        ) {
//            ApiError body = new ApiError(
//                    Instant.now(),
//                    status.value(),
//                    status.getReasonPhrase(),
//                    message,
//                    request.getRequestURI(),
//                    Map.of()
//            );
//            return ResponseEntity.status(status).body(body);
//        }
//    }


package com.example.customermanagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<String> handleCustomerNotFound(
            CustomerNotFoundException exception) {

        return new ResponseEntity<>(
                exception.getMessage(),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<String> handleDuplicateEmail(
            DuplicateEmailException exception) {

        return new ResponseEntity<>(
                exception.getMessage(),
                HttpStatus.CONFLICT
        );
    }

    // To handle InvalidCustomerDataException exception spring already provides exceptions for validation
    // We just need to use @annotations
    // Like @NotBlank(message = "first name is required") private string firstName
    // Then we will use @Valid in controller to trigger validation when request arrives

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        String errorMessage = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        return new ResponseEntity<>(
                errorMessage,
                HttpStatus.BAD_REQUEST
        );
    }

}