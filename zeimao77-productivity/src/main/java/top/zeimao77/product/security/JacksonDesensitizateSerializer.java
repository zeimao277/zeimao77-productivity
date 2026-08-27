package top.zeimao77.product.security;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.ser.std.StdScalarSerializer;


public class JacksonDesensitizateSerializer extends StdScalarSerializer<String> {

    private JacksonDesensitization jacksonDesensitization;

    protected JacksonDesensitizateSerializer() {
        super(String.class);
    }

    @Override
    public ValueSerializer<?> createContextual(SerializationContext ctxt, BeanProperty property) {
        this.jacksonDesensitization = property.getAnnotation(JacksonDesensitization.class);
        return this.jacksonDesensitization != null ? this : ctxt.findNullKeySerializer(property.getType(),property);
    }


    @Override
    public void serialize(String value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
        int type = jacksonDesensitization.type();
        switch (type) {
            case JacksonDesensitization.MOBILEPHONE -> gen.writeString(DesensitizationUtil.mobilephone(value));
            case JacksonDesensitization.IDENTITYCARD -> gen.writeString(DesensitizationUtil.identityCard(value));
            case JacksonDesensitization.EMAIL -> gen.writeString(DesensitizationUtil.email(value));
            case JacksonDesensitization.NAME -> gen.writeString(DesensitizationUtil.name(value));
            case JacksonDesensitization.TELEPHONE -> gen.writeString(DesensitizationUtil.telephone(value));
            default -> gen.writeString(value);
        }
    }
}
