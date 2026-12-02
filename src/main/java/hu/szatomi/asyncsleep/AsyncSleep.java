package hu.szatomi.asyncsleep;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class AsyncSleep {
    public static CompletableFuture<String> start(Duration delay, boolean shouldFail) {
        return CompletableFuture
                .supplyAsync(() -> sleep(delay, shouldFail))
                .thenApply(AsyncSleep::onSuccess)
                .exceptionally(AsyncSleep::onFailure);
    }

    static String onSuccess(String result) {
        return result;
    }

    static String onFailure(Throwable error) {
        Throwable cause = error instanceof CompletionException ? error.getCause() : error;
        return "Hiba: " + cause.getMessage();
    }

    private static String sleep(Duration delay, boolean shouldFail) {
        try {
            Thread.sleep(delay.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("A várakozás megszakadt", e);
        }

        if (shouldFail) {
            throw new IllegalStateException("A future nem sikerült");
        }

        return "End of future";
    }
}
