package tech.mhuang.pacebox.json.jackson;

import tech.mhuang.pacebox.core.date.DatePattern;
import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.core.sugar.Attempt;
import tech.mhuang.pacebox.json.BaseJsonService;
import tools.jackson.core.json.JsonReadFeature;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.type.CollectionType;

import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

/**
 * jackson数据转换工具类
 *
 * @since 1.0.0
 */
public class JacksonJsonService implements BaseJsonService {

    /**
     * objectMapper
     */
    private final ObjectMapper objectMapper;

    public JacksonJsonService() {
        objectMapper = JsonMapper.builder()
                .enable(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY)
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .disable(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES)
                .disable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
                .enable(JsonReadFeature.ALLOW_UNESCAPED_CONTROL_CHARS)
                .defaultDateFormat(new SimpleDateFormat(DatePattern.NORM_DATETIME_PATTERN))
                .build();
    }

    /**
     * converter string
     * @param data data
     * @return string
     * @param <T> data type
     */
    @Override
    public <T> String toString(T data) {
        return Attempt.supply(() -> objectMapper.writeValueAsString(data)).get();
    }

    @Override
    public <T> Map toMap(T data) {
        if (data instanceof String dataStr) {
            return Attempt.supply(() -> objectMapper.readValue(dataStr, Map.class)).get();
        }
        return objectMapper.convertValue(data, Map.class);
    }

    @Override
    public <T> BasicDict toDict(T data) {
        if (data instanceof String dataStr) {
            return Attempt.supply(() -> objectMapper.readValue(dataStr, BasicDict.class)).get();
        }
        return objectMapper.convertValue(data, BasicDict.class);
    }

    @Override
    public <T> T toData(String data, Class<T> clazz) {
        return Attempt.supply(() -> objectMapper.readValue(data, clazz)).get();
    }

    @Override
    public <T> T toData(Map map, Class<T> clazz) {
        return Attempt.supply(() -> objectMapper.convertValue(map, clazz)).get();
    }


    @Override
    public <T> List<T> toList(String data, Class<T> clazz) {
        CollectionType listType = objectMapper.getTypeFactory().constructCollectionType(List.class, clazz);
        return (List<T>) Attempt.supply(() -> objectMapper.readValue(data, listType)).get();
    }

    @Override
    public <T> List<Map> toListMap(List<T> data) {
        return objectMapper.convertValue(data, List.class);
    }

    @Override
    public byte[] toMapByte(Map map) {
        return objectMapper.writeValueAsBytes(map);
    }

    @Override
    public <T> T readToData(byte[] data, Class<T> clazz) {
        return objectMapper.readValue(data, clazz);
    }

    @Override
    public <T> T readToData(Reader reader, Class<T> clazz) {
        return objectMapper.readValue(reader, clazz);
    }
}