package com.github.delciogio.searchengine.common.utils;

import java.util.UUID;

public class IdEngine {

    public static String generateId(){
        return UUID.randomUUID().toString();
    }

    public static boolean validateId(String id){
        if (id == null) return false;
        try {
            UUID.fromString(id);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
