package com.example.springboot_project1.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.springboot_project1.entity.City;

public interface CityService extends IService<City> {
    List<City> listAll();

    List<City> listByCountry(String country);
}
