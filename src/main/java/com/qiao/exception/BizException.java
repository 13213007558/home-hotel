package com.qiao.exception;


import com.qiao.dto.ResultMsg;

public class BizException extends RuntimeException{

	private String code;
	private Object data;

	public BizException(String msg) {
		super(msg);
	}
	public BizException(ResultMsg msg) {
		super(msg.msg);
		this.code=msg.code;
	}

	public BizException(String code , String msg) {
		super(msg);
		this.code = code;
	}

	public BizException(String code , String msg , Object data) {
		super(msg);
		this.code = code;
		this.data = data;
	}
	
	public BizException(String msg, Throwable e){
		super(msg,e);
	}


	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public Object getData() {
		return data;
	}

	public void setData(Object data) {
		this.data = data;
	}
}
