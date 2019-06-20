package com.qiao.util;

public class Constant {

    public static final Integer startTime=7;
    public static final Integer endTime=3;
    public static final String msgModel="【%hotelName%】您预定的房间【%roomNum%】,密码为【%password%】,如有疑问请联系店家，电话：【%phone%】，【%address%】";


    public static final String USER_ATTRIBUTE_NAME = "user";
    public static final String TOKEN_HEADER_NAME = "token";
    public static final Integer PASSWD_LENGTH = 6;
    public static final Integer SALT_LENGTH = 8;

    public static final String OPTIMUS_USER_INFO = "optimus:user:info";
    public static final String OPTIMUS_ROLE_URLS_STR = "optimus:role:urls_str";

    public static final String HOTEL_ROOMS="hotel:rooms:";
    public static final String HOTELS="hotels:";
    public static final String HOTEL="hotel:";


    //    public static final Integer TOKEN_TTL = 10 * 60 * 1000;
    public static final Integer TOKEN_TTL = 4 * 60 * 60 * 1000;
//    public static final Integer TOKEN_TTL = 30 * 24 * 60 * 60 * 1000;


}
