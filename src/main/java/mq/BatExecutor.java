package mq;

public class BatExecutor {

    public static void execute(String xmlPath, String queue, String qm)
            throws Exception {

        ProcessBuilder pb = new ProcessBuilder(
                "cmd.exe", "/c",
                "scripts\\inject_mx.bat",
                xmlPath, queue, qm);

        Process p = pb.start();
        int exit = p.waitFor();

        if (exit != 0) {
            throw new RuntimeException("MQ Injection failed");
        }
    }
}