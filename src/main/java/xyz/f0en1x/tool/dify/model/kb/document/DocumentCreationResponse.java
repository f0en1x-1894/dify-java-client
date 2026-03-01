package xyz.f0en1x.tool.dify.model.kb.document;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * DocumentCreationResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class DocumentCreationResponse implements Serializable {

    private static final long serialVersionUID = -2652446051940791023L;

    /**
     * The created document.
     */
    public static final String SERIALIZED_NAME_DOCUMENT = "document";
    @JsonProperty(SERIALIZED_NAME_DOCUMENT)
    @Nullable
    private Document document;

    /**
     * A batch identifier for tracking indexing progress.
     */
    public static final String SERIALIZED_NAME_BATCH = "batch";
    @JsonProperty(SERIALIZED_NAME_BATCH)
    @Nullable
    private String batch;

}
