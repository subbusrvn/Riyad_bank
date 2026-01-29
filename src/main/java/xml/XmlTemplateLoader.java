package xml;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.nio.charset.StandardCharsets;

public class XmlTemplateLoader {

    public static String load(String path) {
        try {
            return new String(
                    XmlTemplateLoader.class.getClassLoader()
                            .getResourceAsStream(path)
                            .readAllBytes(),
                    StandardCharsets.UTF_8
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}