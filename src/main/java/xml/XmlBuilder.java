package xml;

import java.util.Map;
import java.util.UUID;

public class XmlBuilder {

    public static String build(Map<String, String> data) {

        String xml = XmlTemplateLoader.load("templates/pacs_008_template.xml");

        xml = xml.replace("${EXCHANGE_RATE_BLOCK}",
                XmlBlockResolver.resolveBlock(
                        data.get("INCLUDE_EXCHANGE_RATE"),
                        "templates/blocks/exchange_rate_block.xml"));

        xml = xml.replace("${CATEGORY_PURPOSE_BLOCK}",
                XmlBlockResolver.resolveBlock(
                        data.get("INCLUDE_CATEGORY_PURPOSE"),
                        "templates/blocks/category_purpose_block.xml"));

        xml = xml.replace("${LOCAL_INSTRUMENT_BLOCK}",
                XmlBlockResolver.resolveBlock(
                        data.get("INCLUDE_LOCAL_INSTRUMENT"),
                        "templates/blocks/local_instrument_block.xml"));

        xml = xml.replace("${REMITTANCE_BLOCK}",
                XmlBlockResolver.resolveBlock(
                        data.get("INCLUDE_REMITTANCE"),
                        "templates/blocks/remittance_block.xml"));

        return XmlBlockResolver.replace(xml, data);
    }
}