package com.qiao.repository;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.qiao.model.Hotel;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface HotelRepository extends BaseMapper<Hotel> {


}
