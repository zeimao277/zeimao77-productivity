package top.zeimao77.product.converter;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.ser.std.StdScalarSerializer;
import top.zeimao77.product.exception.BaseServiceRunException;
import top.zeimao77.product.factory.BeanFactory;


public class JacksonConvertSerializer extends StdScalarSerializer<Object> {

    private String propertyName;
    private JacksonConvertion dictDesensitization;

    protected JacksonConvertSerializer() {
        super(Object.class);
    }

    @Override
    public ValueSerializer<?> createContextual(SerializationContext ctxt, BeanProperty property) {
        this.dictDesensitization = property.getAnnotation(JacksonConvertion.class);
        if(dictDesensitization != null)
            this.propertyName = property.getName();
        return this.dictDesensitization != null ? this : ctxt.findNullKeySerializer(property.getType(),property);
    }

    @Override
    public void serialize(Object value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
        if(value instanceof Number) {
            gen.writeNumber(value.toString());
        } else {
            gen.writeString(value.toString());
        }
        String converterBean = this.dictDesensitization.converterBean();
        String format = this.dictDesensitization.format();
        try {
            IConverter bean = BeanFactory.DEFAULT.getBean(converterBean, IConverter.class);
            if(bean != null) {
                String name = bean.getName(value);
                gen.writeStringProperty(this.propertyName + "_name","simple".equalsIgnoreCase(format)
                        ? name
                        : String.format("[%s]%s",value,name)
                );
            }
        }catch (BaseServiceRunException e) {
        }
    }
}
