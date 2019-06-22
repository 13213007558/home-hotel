package com.qiao.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;

/**
 * Created by wangLinLin on 2017/11/18.
 */
public class MD5Util
{

	/**
	 * 获取MD5
	 * @param strInput 输入字符串
	 * @String
	 */
	public static String encryptMD5(String strInput) {
		String strOutput = new String("");
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			md.update(strInput.getBytes());
			byte b[] = md.digest();
			for (int i = 0; i < b.length; i++) {
				char[] digit = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
				char[] ob = new char[2];
				ob[0] = digit[(b[i] >>> 4) & 0X0F];
				ob[1] = digit[b[i] & 0X0F];
				strOutput += new String(ob);
			}
		} catch (NoSuchAlgorithmException nsae) {
			throw new RuntimeException(nsae);
		}

		return strOutput;
	}


	public static String createHotelToken(Long hotelId){
		String current=Long.toString(new Date().getTime());
		String r=current.replace("1","qqq").replace("0",Long.toString(hotelId));
		return encryptMD5(r);

	}

	public static String getHotelTokenOne(String token){
		return token.substring(0, 12);

	}

	public static String getHotelTokenTwo(String token){
		return token.substring(12);

	}







}
