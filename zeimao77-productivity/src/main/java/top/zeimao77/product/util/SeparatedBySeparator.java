package top.zeimao77.product.util;

import java.util.ArrayList;

public class SeparatedBySeparator {

    private char expectancy = 0x5C;  // 转义符 缺省值:'\'
    private char separator = 0x7C;  // 分隔符 缺省值:'|'
    private String parameter;
    private ArrayList<String> values = new ArrayList<>();

    public SeparatedBySeparator (String parameter) {
        this.parameter = parameter;
    }

    public SeparatedBySeparator(String parameter, char separator) {
        this.separator = separator;
        this.parameter = parameter;
    }

    public SeparatedBySeparator(String parameter, char separator, char expectancy) {
        this.expectancy = expectancy;
        this.separator = separator;
        this.parameter = parameter;
    }

    public void parse() {
        if(AssertUtil.isEmpty(this.parameter))
            return;
        StringBuilder curr = new StringBuilder();
        boolean escaped = false;
        for (int j = 0; j < this.parameter.length(); j++) {
            char c = this.parameter.charAt(j);
            if(escaped) {
                if(c == separator) {
                    curr.append(separator);
                    escaped = false;
                } else if(c == expectancy) {
                    curr.append(expectancy);
                } else {
                    curr.append(expectancy).append(c);
                    escaped = false;
                }
            } else if(c == expectancy) {
                escaped = true;
            } else if(c == separator) {
                this.values.add(curr.toString());
                curr.setLength(0);
            } else {
                curr.append(c);
            }
        }
        this.values.add(curr.toString());
    }

    public String getValue(int index) {
        if(this.values.isEmpty())
            this.parse();
        int i = index > 0 ? index - 1 : values.size() + index;
        return i >= values.size() || i < 0 ? null : values.get(i);
    }

    public ArrayList<String> getValues() {
        if(this.values.isEmpty())
            this.parse();
        return values;
    }
}
