package xyz.f0en1x.tool.dify.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;
import xyz.f0en1x.tool.dify.model.ErrorResponse;

@Data
@EqualsAndHashCode(callSuper = true)
public class DifyApiException extends RuntimeException {

    private static final long serialVersionUID = -503563244151706990L;

    private final Integer status;
    private final String code;

    public DifyApiException(String message) {
        super(message);
        this.status = null;
        this.code = null;
    }

    public DifyApiException(String message, Throwable cause) {
        super(message, cause);
        this.status = null;
        this.code = null;
    }

    public DifyApiException(Integer status, String code, String message) {
        super(message);
        this.status = status;
        this.code = code;
    }

    public DifyApiException(ErrorResponse errorResponse) {
        super(errorResponse.getMessage());
        this.status = errorResponse.getStatus();
        this.code = errorResponse.getCode();
    }

    public DifyApiException(ErrorResponse errorResponse, Throwable cause) {
        super(errorResponse.getMessage(), cause);
        this.status = errorResponse.getStatus();
        this.code = errorResponse.getCode();
    }
}
