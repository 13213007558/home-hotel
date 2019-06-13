package com.qiao.model;


import com.baomidou.mybatisplus.activerecord.Model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
public abstract class   BaseEntity extends Model<BaseEntity> {

    private Date modifiedOn;  //修改时间
    private Date createdOn;   //创建时间
    private String createdBy="qiao";   //创建人
    private String modifiedBy="qiao";    //修改人

    public BaseEntity add(BaseEntity baseEntity ){
        baseEntity.setCreatedOn(new Date());
        return  baseEntity;

    }
    public  BaseEntity add(String createdBy,BaseEntity baseEntity ){
        baseEntity.setCreatedOn(new Date());
        baseEntity.setCreatedBy(createdBy);
        return  baseEntity;

    }
    public  BaseEntity update(BaseEntity baseEntity){
        baseEntity.setModifiedOn(new Date());
        return  baseEntity;

    }
    public BaseEntity update(String modifiedBy,BaseEntity baseEntity){
        baseEntity.setModifiedOn(new Date());
        baseEntity.setModifiedBy(modifiedBy);
        return  baseEntity;

    }

}
