package com.example.common;

import java.util.Map;

public class ResponseEnvelope {
    public boolean ok;
    public Object data;
    public Map<String, Object> error;

    public static ResponseEnvelope success(Object data) {
        ResponseEnvelope e = new ResponseEnvelope();
        e.ok = true;
        e.data = data;
        return e;
    }

    public static ResponseEnvelope error(String code, String message) {
        ResponseEnvelope e = new ResponseEnvelope();
        e.ok = false;
        e.error = Map.of("code", code, "message", message);
        return e;
    }
}
