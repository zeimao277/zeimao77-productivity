package top.zeimao77.product.exception;

/**
 * 不受检查的异常
 */
public class BaseServiceRunException extends RuntimeException implements ExceptionCodeDefinition {

    private Integer code;

    public static BaseServiceRunException buildByNullPointer(Integer code,NullPointerException e) {
        StackTraceElement[] stackTrace = e.getStackTrace();
        String errMsg = stackTrace.length > 0 && stackTrace[0] != null
                ? "空指针,位置:" + stackTrace[0].getFileName() + stackTrace[0].getLineNumber()
                : "空指针,无位置信息";
        if(e.getMessage() != null)
            errMsg = errMsg + "," + e.getMessage();
        return new BaseServiceRunException(code,errMsg,e);
    }

    public BaseServiceRunException(Integer code, String message, Throwable cause) {
        super(message, cause);
        this.code = code | CONVERTIBLE;
    }

    public BaseServiceRunException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public BaseServiceRunException(String message, Throwable cause) {
        super(message,cause);
        this.code = APPERR | CONVERTIBLE;
    }

    public BaseServiceRunException(String message) {
        super(message);
        this.code = APPERR;
    }

    public Integer getCode() {
        return code;
    }

}
