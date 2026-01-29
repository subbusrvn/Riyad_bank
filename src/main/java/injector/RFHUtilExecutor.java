package injector;

import java.io.IOException;

public class RFHUtilExecutor {


    public static void inject(String xmlPath) throws IOException {
        new ProcessBuilder(
                "cmd.exe",
                "/c",
                "scripts\inject_mx.bat " + xmlPath
        ).start();
    }
}