package com.sugarfit.template.util;

import java.util.UUID;

public class RequestIdGenerator {

    private RequestIdGenerator() {

    }

    public static String generate() {
        return UUID.randomUUID().toString();
    }
}
