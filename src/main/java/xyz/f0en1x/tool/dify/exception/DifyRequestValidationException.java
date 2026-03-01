package xyz.f0en1x.tool.dify.exception;

/**
 * Exception thrown when validation fails
 *
 * @author f0en1x
 */
public class DifyRequestValidationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DifyRequestValidationException(String message) {
        super(message);
    }

    public DifyRequestValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}

