package com.example.demo.service;

import com.example.demo.annotation.HideValue;
import com.example.demo.model.MyEnum;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MyService {

    public List<MyEnum> getEnumValues() {
        return Arrays.stream(MyEnum.class.getFields())
                .filter(field -> !field.isAnnotationPresent(HideValue.class))
                .map(field -> MyEnum.valueOf(field.getName()))
                .collect(Collectors.toList());
    }
}
