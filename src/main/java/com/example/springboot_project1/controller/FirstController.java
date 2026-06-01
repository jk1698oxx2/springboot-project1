package com.example.springboot_project1.controller;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot_project1.common.Result;
import com.example.springboot_project1.entity.City;
import com.example.springboot_project1.service.CityService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/query")
@RequiredArgsConstructor
@Tag(name="firstController", description = "可查全部或傳入Country單一地區")
public class FirstController {

    private final CityService cityService;

    @GetMapping("/")
    @Operation(summary = "查詢City", description = "預設只查前 10 筆，或傳入Country單一地區")
    public Result<List<City>> getCities(@RequestParam(required = false) String country) {
        
        if (StringUtils.isNotBlank(country) && country.length() > 3) {
            throw new IllegalArgumentException("國家代碼不合法！請輸入 3 碼英文");
        }

        if (StringUtils.isNotBlank(country)) {
            List<City> data = cityService.listByCountry(country);
            
            if (data == null || data.isEmpty()) {
                throw new IllegalArgumentException("查無此國家代碼的城市資料！");
            }
            
            return Result.success(data);
        }
        
        List<City> data = cityService.listAll();
        return Result.success(data);
    }
}