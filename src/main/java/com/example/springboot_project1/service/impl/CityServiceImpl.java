package com.example.springboot_project1.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot_project1.entity.City;
import com.example.springboot_project1.mapper.CityMapper;
import com.example.springboot_project1.service.CityService;

@Service
public class CityServiceImpl extends ServiceImpl<CityMapper, City> implements CityService {

    @Override
    public List<City> listAll() {
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<City> queryWrapper = new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        queryWrapper.last("LIMIT 10");

        return this.list(queryWrapper);
    }

    @Override
    public List<City> listByCountry(String countryCode) {
        return baseMapper.selectByCountry(countryCode);
    }
}
