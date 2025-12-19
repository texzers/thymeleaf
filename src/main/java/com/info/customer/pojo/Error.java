package com.info.customer.pojo;

public class Error {
    private int errorCode;

    private String msg;

    public Error(int errorCode, String msg) {
        this.errorCode = errorCode;
        this.msg = msg;
    }

    public Error() {
    }

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
