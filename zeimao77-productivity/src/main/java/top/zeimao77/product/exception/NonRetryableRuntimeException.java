package top.zeimao77.product.exception;

/**
 * 可重试的异常
 */
public class NonRetryableRuntimeException extends BaseServiceRunException {

    public NonRetryableRuntimeException(Integer code, String message, Throwable cause) {
        super(code | NONRETRYABLE,message, cause);
    }

    public NonRetryableRuntimeException(Integer code, String message) {
        super(code | NONRETRYABLE,message);
    }

    public NonRetryableRuntimeException(String message, Throwable cause) {
        super(APPERR | NONRETRYABLE | CONVERTIBLE,message,cause);
    }

    public NonRetryableRuntimeException(String message) {
        super(APPERR | NONRETRYABLE,message);
    }

}
