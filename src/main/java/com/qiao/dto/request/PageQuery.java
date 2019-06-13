package com.qiao.dto.request;

import com.baomidou.mybatisplus.mapper.Condition;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 分页条件查询封装bean
 * @author Aiqing
 * @date 2017/12/16
 */
@Data
public class PageQuery {


    /**
     * 页码默认从第1页开始
     */
    private Integer page = 1;

    /**
     * 默认每页记录数为20条
     */
    
    private Integer pageSize = 20;

    private Date startDate;

    private Date endDate;
    /**
     * 查询关键字
     */
    private String keyWords;

    private List<Condition> extQueryField = new ArrayList<>();


    public PageQuery(Integer page, Integer pageSize) {
        this.page = page;
        this.pageSize = pageSize;
    }

    public PageQuery addQueryCondition(Condition condition){
        this.getExtQueryField().add(condition);
        return this;
    }


}
