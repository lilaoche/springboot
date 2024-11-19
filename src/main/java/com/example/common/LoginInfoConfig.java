package com.example.common;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class LoginInfoConfig {

    public static Map<Integer, String> CURRENT_USER_MAP = new HashMap<>();
}
