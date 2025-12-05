package com.example.demo.service;

import com.example.demo.model.MyEnum;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
public class MyServiceTest {

    @Autowired
    private MyService myService;

    @Test
    public void testGetEnumValues() {
        List<MyEnum> enumValues = myService.getEnumValues();
        assertEquals(2, enumValues.size());
        assertFalse(enumValues.contains(MyEnum.VALUE_B));
    }
}
