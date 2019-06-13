package com.qiao.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.io.Serializable;

/**
 * 公共返回体
 *
 * @author qiao
 */
public class ResultData<T> implements Serializable {

    private static final long serialVersionUID = -6066208265308733603L;

    public static final String OK_CODE = "0";

    public static final String OK_MSG = "操作成功";

    public static final ResultData OK = new ResultData(OK_CODE, OK_MSG);

    private String code;

    private String msg;

    private T data;

    public ResultData() {
    }

    public ResultData(Boolean ok, ResultData failedResult) {
        this.code = ok ? ResultData.OK_CODE : failedResult.getCode();
        this.msg = ok ? OK_MSG : failedResult.getMsg();

    }

    public ResultData(String code) {
        this.code = code;
    }

    public ResultData(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public ResultData(String code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public static ResultData ok(){
        ResultData resultData = new ResultData();
        resultData.setCode(OK_CODE);
        resultData.setMsg(OK_MSG);
        return resultData;
    }

    public static ResultData ok(String msg){
        ResultData resultData = new ResultData();
        resultData.setCode(OK_CODE);
        resultData.setMsg(msg);
        return resultData;
    }

    public static <T> ResultData<T> ok(T data) {
        ResultData<T> resultData = new ResultData<>();
        resultData.setCode(OK_CODE);
        resultData.setMsg(OK_MSG);
        resultData.setData(data);
        return resultData;
    }

    public ResultData(ResultMsg msg) {
        this.code = msg.code;
        this.msg = msg.msg;
    }

    public ResultData(ResultMsg msg, T data) {
        this.code = msg.code;
        this.msg = msg.msg;
        this.data = data;
    }


    @JsonIgnore
    public Boolean isOk() {
        return OK_CODE.equals(this.code);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }


    @Override
    public String toString() {
        return "ResultData{" +
                "code='" + code + '\'' +
                ", msg='" + msg + '\'' +
                ", data=" + data +
                '}';
    }
}
