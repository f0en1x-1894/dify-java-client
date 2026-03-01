package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * RetrieveRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class RetrieveRequest implements Serializable {

    private static final long serialVersionUID = 5241734405051459433L;

    /**
     * The search query string.
     */
    public static final String SERIALIZED_NAME_QUERY = "query";
    @JsonProperty(SERIALIZED_NAME_QUERY)
    @Nonnull
    private String query;

    /**
     * The retrieval model configuration.
     */
    public static final String SERIALIZED_NAME_RETRIEVAL_MODEL = "retrieval_model";
    @JsonProperty(SERIALIZED_NAME_RETRIEVAL_MODEL)
    @Nullable
    private RetrieveRequestRetrievalModel retrievalModel;

}
