package tech.mhuang.pacebox.json.jackson;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import tech.mhuang.pacebox.core.date.DatePattern;
import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.core.sugar.Attempt;
import tech.mhuang.pacebox.json.BaseJsonService;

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
        objectMapper = new ObjectMapper().findAndRegisterModules();
        objectMapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        objectMapper.disable(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES);
        objectMapper.setDateFormat(new SimpleDateFormat(DatePattern.NORM_DATETIME_PATTERN));
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        objectMapper.registerModules(new JavaTimeModule()); // 解决 LocalDateTime 的序列化
        objectMapper.configure(JsonReadFeature.ALLOW_UNESCAPED_CONTROL_CHARS.mappedFeature(), true);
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
}