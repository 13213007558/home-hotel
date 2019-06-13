package com.qiao.repository;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.qiao.model.HotelUserLoginRecord;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface HotelUserLoginRepository extends BaseMapper<HotelUserLoginRecord> {


}
