package com.qiao.model;

import com.baomidou.mybatisplus.activerecord.Model;
import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.util.Date;

@TableName("custom_img")
@Data
@ToString
public class CustomImg  extends Model<CustomImg> {
  @TableId(type = IdType.AUTO)
  private Long id;    //自增id
  private Long customId;  //客户id
  private String img;   //图片路径
  private Boolean isDelete=false;    //是否删除
  private Date  createdOn;//上传时间

  public CustomImg(Long customId,String img){
    this.customId=customId;
    this.img=img;
    this.createdOn=new Date();
  }

  @Override
  protected Serializable pkVal() {
    return this.id;
  }

}
