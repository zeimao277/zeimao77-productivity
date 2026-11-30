package top.zeimao77.product.jobs;

import static top.zeimao77.product.exception.ExceptionCodeDefinition.*;

public interface JobExec {

    int SUCCESSED = 1,FAILED = APPERR;

    class Result<T> {

        public static final Result SUCCESS = new Result(SUCCESSED,"OK",null);
        public static final <T> Result<T> fail(Integer code,String msg,T data) {
            Result result = new Result(code,msg,data);
            return result;
        }

        public static final <T> Result<T> success(T data) {
            return new Result(SUCCESSED,"OK",data);
        }

        private Integer resultCode;
        private String resultMsg;
        private T data;

        public boolean success() {
            return this.resultCode.equals(SUCCESSED);
        }

        public int retrieable() {
            if ((this.resultCode & RETRYABLE) == RETRYABLE) return 1;
            if ((this.resultCode & NONRETRYABLE) == NONRETRYABLE) return -1;
            return 0;
        }

        /**
         * @param resultCode 响应码
         * @param resultMsg 响应消息
         * @param data 携带一个数据
         */
        public Result(Integer resultCode, String resultMsg,T data) {
            this.resultCode = resultCode;
            this.resultMsg = resultMsg;
            this.data = data;
        }

        public Integer getResultCode() {
            return resultCode;
        }

        public void setResultCode(Integer resultCode) {
            this.resultCode = resultCode;
        }

        public String getResultMsg() {
            return resultMsg;
        }

        public void setResultMsg(String resultMsg) {
            this.resultMsg = resultMsg;
        }

        public T getData() {
            return data;
        }

        public void setData(T data) {
            this.data = data;
        }
    }

}
