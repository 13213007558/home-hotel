package com.qiao.repository;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.qiao.model.CustomImg;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;


@Mapper
@Repository
public interface CustomerImgRepository extends BaseMapper<CustomImg>{

}
