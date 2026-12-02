package hu.szatomi.asyncsleep;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

        out.println("A főprogram elindult");
        AsyncSleep.start(Duration.ofSeconds(2), false).thenAccept(out::println);

        for (int second = 1; second <= 3; second++) {
            Thread.sleep(1000);
            out.println("A főprogram " + second + " másodperce fut");
        }

        out.println("A főprogram véget ért");
    }
}
