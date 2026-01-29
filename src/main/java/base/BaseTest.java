package base;

import utils.DriverFactory;

public class BaseTest {
    protected WebDriver driver;


    @BeforeMethod
    public void setup() {
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("app.url"));
    }


    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}