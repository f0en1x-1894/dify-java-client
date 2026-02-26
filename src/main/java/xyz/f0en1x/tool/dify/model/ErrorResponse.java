package xyz.f0en1x.tool.dify.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * ErrorResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ErrorResponse implements Serializable {

    private static final long serialVersionUID = -5593467019601535847L;

    public static final String SERIALIZED_NAME_STATUS = "status";
    @JsonProperty(SERIALIZED_NAME_STATUS)
    @Nullable
    private Integer status;

    public static final String SERIALIZED_NAME_CODE = "code";
    @JsonProperty(SERIALIZED_NAME_CODE)
    @Nullable
    private String code;

    public static final String SERIALIZED_NAME_MESSAGE = "message";
    @JsonProperty(SERIALIZED_NAME_MESSAGE)
    @Nullable
    private String message;

}
