package Interpreter;

import java.util.HashMap;
import java.util.Map;

public class Context {
    private Map<String, Boolean> map = new HashMap<>();

    // 设置变量值
    public void setValue(String key, boolean value) {
        map.put(key, value);
    }

    // 获取变量值
    public boolean getValue(String key) {
        return map.get(key);
    }
}
