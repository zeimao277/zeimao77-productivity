package top.zeimao77.product.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.*;
import tools.jackson.databind.ext.javatime.deser.LocalDateDeserializer;
import tools.jackson.databind.ext.javatime.deser.LocalTimeDeserializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateSerializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateTimeSerializer;
import tools.jackson.databind.ext.javatime.ser.LocalTimeSerializer;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class JsonBeanUtil {

    private static Logger logger = LoggerFactory.getLogger(JsonBeanUtil.class);
    public static final JsonBeanUtil DEFAULT = new JsonBeanUtil();

    public JsonMapper jsonMapper;

    public JsonBeanUtil(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    private JsonBeanUtil(){
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addSerializer(LocalDateTime.class,new LocalDateTimeSerializer(LocalDateTimeUtil.STANDARDDATETIMEFORMATTER));
        simpleModule.addDeserializer(LocalDateTime.class,new ValueDeserializer<LocalDateTime>() {
            @Override
            public LocalDateTime deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
                String text = p.getText();
                return LocalDateTimeUtil.smartParse(text);
            }
        });
        simpleModule.addSerializer(LocalDate.class,new LocalDateSerializer(LocalDateTimeUtil.STANDARDDATEFORMATTER));
        simpleModule.addDeserializer(LocalDate.class,new LocalDateDeserializer(LocalDateTimeUtil.STANDARDDATEFORMATTER));
        simpleModule.addSerializer(LocalTime.class,new LocalTimeSerializer(LocalDateTimeUtil.STANDARDTIMEFORMATTER));
        simpleModule.addDeserializer(LocalTime.class,new LocalTimeDeserializer(LocalDateTimeUtil.STANDARDTIMEFORMATTER));
        simpleModule.addSerializer(StringOptional.class,new ValueSerializer<StringOptional>() {
            @Override
            public void serialize(StringOptional value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
                gen.writeString(value.isBlank() ? null : value.get());
            }
        });
        simpleModule.addDeserializer(StringOptional.class,new ValueDeserializer<StringOptional>() {
            @Override
            public StringOptional deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
                if (p.hasToken(JsonToken.VALUE_STRING)) {
                    return new StringOptional(p.getText());
                }
                return StringOptional.empty();
            }
        });
        jsonMapper = JsonMapper.builder().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,false).addModule(simpleModule).build();
    }

    /**
     * 对象转JSON字符串
     * @param obj 对象
     * @return JSON字符串
     */
    public String toJsonString(Object obj) {
        String s = null;
        try {
            s = jsonMapper.writeValueAsString(obj);
        } catch (JacksonException e) {
            logger.error("BEAN转换JSON出错:{}",e);
        }
        return s;
    }

    /**
     * JSON字符串转对象
     * @param str JSON字符串
     * @param clazz 目标类
     * @param <T> 目标对象类型
     * @return 转换结果
     */
    public <T> T toBean(String str,Class<T> clazz) {
        T t = null;
        try {
            t = jsonMapper.readValue(str,clazz);
        } catch (JacksonException e) {
            logger.error("JSON转换BEAN出错:{}",e);
        }
        return t;
    }

    public String read(String json,String path) {
        String result = null;
        try {
            JsonNode jsonNode = jsonMapper.readTree(json);
            result = jsonNode.findPath(path).asText();
        } catch (JacksonException e) {
            logger.error("JSON读取出错:{}",e);
        }
        return result;
    }

    public JsonMapper getObjectMapper() {
        return jsonMapper;
    }




}
