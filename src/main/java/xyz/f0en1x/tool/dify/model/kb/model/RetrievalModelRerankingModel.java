package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * Configuration for the rerank model.
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class RetrievalModelRerankingModel implements Serializable {

    private static final long serialVersionUID = 954704570860746199L;

    /**
     * The provider of the rerank model.
     */
    public static final String SERIALIZED_NAME_RERANKING_PROVIDER_NAME = "reranking_provider_name";
    @JsonProperty(SERIALIZED_NAME_RERANKING_PROVIDER_NAME)
    @Nullable
    private String rerankingProviderName;

    /**
     * The name of the rerank model.
     */
    public static final String SERIALIZED_NAME_RERANKING_MODEL_NAME = "reranking_model_name";
    @JsonProperty(SERIALIZED_NAME_RERANKING_MODEL_NAME)
    @Nullable
    private String rerankingModelName;

}
