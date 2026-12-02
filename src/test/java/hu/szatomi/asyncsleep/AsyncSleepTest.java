package hu.szatomi.asyncsleep;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AsyncSleepTest {
    @Test
    void successHandlerReturnsResult() throws Exception {
        String result = AsyncSleep.start(Duration.ofSeconds(2), false).get(3, TimeUnit.SECONDS);

        assertEquals("End of future", result);
    }

    @Test
    void failureHandlerReturnsErrorMessage() throws Exception {
        String result = AsyncSleep.start(Duration.ofSeconds(2), true).get(3, TimeUnit.SECONDS);

        assertEquals("Hiba: A future nem sikerült", result);
    }
}
