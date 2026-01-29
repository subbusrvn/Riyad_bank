package tests;

import config.ConfigReader;
import data.ExcelReader;
import mq.BatExecutor;
import org.testng.annotations.Test;
import xml.XmlBuilder;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class PaymentMXFlowTest {

    @Test
    public void executePayments() throws Exception {

        List<Map<String, String>> rows =
                ExcelReader.read("test-data/mx_pacs008_FULL.xlsx");

        for (Map<String, String> data : rows) {

            String xml = XmlBuilder.build(data);
            String fileName = "output/generated-xml/pacs008_"
                    + data.get("TC_ID") + ".xml";

            Files.writeString(Path.of(fileName), xml);

            BatExecutor.execute(
                    fileName,
                    ConfigReader.get("mq.queue"),
                    ConfigReader.get("mq.qm")
            );
        }
    }
}