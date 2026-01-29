package xml;

import java.util.Map;

public class XmlBlockResolver {

    public static String resolveBlock(String flag, String blockPath) {
        if ("Y".equalsIgnoreCase(flag)) {
            return XmlTemplateLoader.load(blockPath);
        }
        return "";
    }

    public static String replace(String xml, Map<String, String> data) {
        for (Map.Entry<String, String> e : data.entrySet()) {
            xml = xml.replace("${" + e.getKey() + "}", e.getValue());
        }
        return xml;
    }
}