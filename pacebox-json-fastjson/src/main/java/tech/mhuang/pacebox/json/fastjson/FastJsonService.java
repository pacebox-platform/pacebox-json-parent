package tech.mhuang.pacebox.json.fastjson;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.json.BaseJsonService;

import java.io.Reader;
import java.util.List;
import java.util.Map;

/**
 * fastjson数据转换工具类
 *
 * @since 1.0.0
 */
public class FastJsonService implements BaseJsonService {

    public FastJsonService(){

    }
    /**
     * toString
     * @param data data
     * @return string
     * @param <T> dataType
     */
    @Override
    public <T> String toString(T data) {
        return JSON.toJSONString(data);
    }

    @Override
    public <T> Map toMap(T data) {
        return JSONObject.from(data).to(Map.class);
    }

    @Override
    public <T> BasicDict toDict(T data) {
        return JSONObject.from(data).to(BasicDict.class);
    }

    @Override
    public <T> T toData(String data, Class<T> clazz) {
        return JSON.parseObject(data, clazz);
    }

    @Override
    public <T> T toData(Map map, Class<T> clazz) {
        return JSONObject.from(map).to(clazz);
    }

    @Override
    public <T> List<T> toList(String data, Class<T> clazz) {
        return JSONArray.parseArray(data, clazz);
    }

    @Override
    public <T> List<Map> toListMap(List<T> data) {
        return toList(toString(data), Map.class);
    }

    @Override
    public  byte[] toMapByte(Map map) {
        return JSONObject.from(map).to(byte[].class);
    }

    @Override
    public <T> T readToData(byte[] data, Class<T> clazz) {
        return JSONObject.from(data).to(clazz);
    }

    @Override
    public <T> T readToData(Reader reader, Class<T> clazz) {
        return JSONObject.from(reader).to(clazz);
    }
}