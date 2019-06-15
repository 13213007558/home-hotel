package com.qiao.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {

  public static Date getDate(String dateStr,String pattern){
    try {
      SimpleDateFormat formatter = new SimpleDateFormat(pattern);
      Date strtodate = formatter.parse(dateStr);
      return strtodate;
    } catch (ParseException e) {
      e.printStackTrace();
      throw new IllegalArgumentException("pattern is error");
    }
  }

  public static String formatDate(Date date, String pattern) {
    if (date == null) throw new IllegalArgumentException("date is null");
    if (pattern == null) throw new IllegalArgumentException("pattern is null");

    SimpleDateFormat formatter = new SimpleDateFormat(pattern/*, Locale.US*/);
//        formatter.setTimeZone(TimeZone.getTimeZone("GMT"));
    return formatter.format(date);
  }
}
