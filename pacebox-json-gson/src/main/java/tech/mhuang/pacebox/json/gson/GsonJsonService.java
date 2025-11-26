package tech.mhuang.pacebox.json.gson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.core.util.CollectionUtil;
import tech.mhuang.pacebox.json.BaseJsonService;

import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GsonJsonService implements BaseJsonService {

    private final Gson gson;

    public GsonJsonService() {
        this.gson = new GsonBuilder()
                .enableComplexMapKeySerialization()
                .disableHtmlEscaping()
                .create();
    }

    @Override
    public <T> String toString(T data) {
        return gson.toJson(data);
    }

    @Override
    public <T> Map toMap(T data) {
        String str = toString(data);
        return toData(str, Map.class);
    }

    @Override
    public <T> BasicDict toDict(T data) {
        String str = toString(data);
        return toData(str, BasicDict.class);
    }

    @Override
    public <T> T toData(String data, Class<T> clazz) {
        return gson.fromJson(data, clazz);
    }

    @Override
    public <T> T toData(Map map, Class<T> clazz) {
        String str = toString(map);
        return toData(str, clazz);
    }

    @Override
    public <T> List<T> toList(String data, Class<T> clazz) {
        List<Map> mapList = gson.fromJson(data, List.class);
        List<T> dataRstList = CollectionUtil.capacity(ArrayList.class, mapList.size());
        mapList.stream().map(map -> toData(map, clazz)).forEach(dataRstList::add);
        return dataRstList;
    }

    @Override
    public <T> List<Map> toListMap(List<T> data) {
        return toList(toString(data), Map.class);
    }

    @Override
    public byte[] toMapByte(Map map) {
        return gson.fromJson(toString(map), byte[].class);
    }

    @Override
    public <T> T readToData(byte[] data, Class<T> clazz) {
        return gson.fromJson(new String(data, StandardCharsets.UTF_8),clazz);
    }

    @Override
    public <T> T readToData(Reader reader, Class<T> clazz) {
        return gson.fromJson(reader,clazz);
    }
}
