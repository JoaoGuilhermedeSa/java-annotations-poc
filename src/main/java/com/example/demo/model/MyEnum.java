package com.example.demo.model;

import com.example.demo.annotation.HideValue;

public enum MyEnum {
    VALUE_A,
    @HideValue
    VALUE_B,
    VALUE_C;
}
