package com.example.springboot_project1.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot_project1.entity.City;

@Mapper
public interface CityMapper extends BaseMapper<City> {
    List<City> selectByCountry(String countryCode);
}
