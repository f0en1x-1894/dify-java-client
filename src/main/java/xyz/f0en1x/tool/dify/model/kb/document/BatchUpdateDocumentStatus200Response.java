package xyz.f0en1x.tool.dify.model.kb.document;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * BatchUpdateDocumentStatus200Response
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class BatchUpdateDocumentStatus200Response implements Serializable {

    private static final long serialVersionUID = 7689247101841032674L;

    /**
     * The result of the operation.
     */
    public static final String SERIALIZED_NAME_RESULT = "result";
    @JsonProperty(SERIALIZED_NAME_RESULT)
    @Nullable
    private String result;

}
