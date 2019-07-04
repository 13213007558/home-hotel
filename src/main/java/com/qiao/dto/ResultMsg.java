package com.qiao.dto;

public enum ResultMsg {
	OK("0","ok"),
	ERROR("800001","系统错误"),
	ERROR_REQUEST_INFO("800002","请求参数有错误"),
	ERROR_Login("900001","未登录"),
	ERROR_USER_EXIST("800012", "该用户已经存在"),
	ERROR_USER_PASSWORD_ERROR("800003", "密码错误"),
	ERROR_JWT_TOKEN_PARSE_ERROR("800004","token签名错误"),
	ERROR_USER_NOT_EXIST("800005","用户不存在"),
	ERROR_URL_FILTER_NOT_PASS("800006","没有访问权限"),
	ERROR_ROLE_NOT_EXIST("800007","角色不存在" ),
	ERROR_TOKEN_EXPIRED("800008","token过期,请重新登录"),
	ERROR_TOKEN_SIGNATURE("800009","token解析失败"),
	ERROR_JWT_TOKEN_NOT_EXIST("800011","token为空 请登陆"),
	ERROR_REDIS_CONNECT_FAIL("800010","redis连接失败" ),
	has_no_city_access("800013", "没有该城市操作权限"),
	ERROR_USER_INVALID("800014","用户已经被禁用" ),
	ERROR_down_load("800015","下载服务有点忙 请稍后再试" ),
	ERROR_Hotel_NO_EXIST("100007","店铺不存在" ),
	ERROR_Room_NO_EXIST("100008","房间不存在" ),
	ERROR_DELETE_ERROR("100009","没有该操作权限" ),
	ERROR_Room_Num_EXIST("100010","房间号已存在" ),
	ERROR_TOKEN("100011","二维码不正确，请联系商家更新二维码" ),
	ERROR_In_Time("200009","不在入住时间，请拨打电话%$%咨询详情" ),
	ERROR_Customer_In("200010","未获取到入住信息，如有疑问，请拨打电话%$%咨询详情" ),
	ERROR_Customer("200011","您的信息不存在，请联系民宿" ),
	ERROR_Customer_Not_Exist("200012","该用户信息不存在" ),
	ERROR_Room_In("200013","该房间已有用户" ),
	ERROR_Customer_IN("100014","该用户已经入住，不能修改信息" ),	;

	
	public String code;
	public String msg;
	
	private ResultMsg(String code, String msg) {  
        this.code = code;  
        this.msg = msg;  
    }

    public ResultMsg replace(String phone){
		this.msg=this.msg.replace("%$%",phone);
		return this;
	}

	public String getCode() {
		return code;
	}

	public String getMsg() {
		return msg;
	}

	public ResultData convertToResultData() {
		return new ResultData(code, msg);
	}
	
	
}
