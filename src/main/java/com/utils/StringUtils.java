package com.utils;

/**
 * String helpers, including exception message extraction.
 *
 * <p>{@link #rootMessage} was previously a private helper in
 * {@code BotManager}, used by every log line that reports a caught
 * exception: it walks down the cause chain and returns the deepest
 * human-readable message, falling back to the class name.</p>
 */
public final class StringUtils {

    private StringUtils() {
    }

    /**
     * Returns the message of the deepest cause of {@code throwable}; when it
     * has no message, the exception class' simple name is returned instead.
     * Never returns {@code null}.
     */
    public static String rootMessage(Throwable throwable) {
        Throwable cause = throwable;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        String message = cause.getMessage();
        return message == null ? cause.getClass().getSimpleName() : message;
    }
}
