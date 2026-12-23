package th.ac.cdti.rottenpotatoes.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import th.ac.cdti.rottenpotatoes.service.MovieNotFoundException;

/**
 * Exception to status, in one place for every controller: an unknown movie id is a 404 whose
 * body follows RFC 9457 (Problem Details). Spring fills in "instance" with the request path.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

  @ExceptionHandler(MovieNotFoundException.class)
  public ProblemDetail movieNotFound(MovieNotFoundException e) {
    return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
  }
}
