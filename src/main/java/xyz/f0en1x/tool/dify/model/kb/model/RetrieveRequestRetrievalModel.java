package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * RetrieveRequestRetrievalModel
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class RetrieveRequestRetrievalModel implements Serializable {

    private static final long serialVersionUID = -595005681946586976L;

    @Getter
    @AllArgsConstructor
    public enum SearchMethodEnum {
        HYBRID_SEARCH("hybrid_search"),
        SEMANTIC_SEARCH("semantic_search"),
        FULL_TEXT_SEARCH("full_text_search"),
        KEYWORD_SEARCH("keyword_search");

        @JsonValue
        private final String value;

        @JsonCreator
        public static SearchMethodEnum fromValue(String value) {
            for (SearchMethodEnum b : SearchMethodEnum.values()) {
                if (b.value.equalsIgnoreCase(value)) {
                    return b;
                }
            }
            return null;
        }
    }

    /**
     * The search method to use for retrieval.
     */
    public static final String SERIALIZED_NAME_SEARCH_METHOD = "search_method";
    @JsonProperty(SERIALIZED_NAME_SEARCH_METHOD)
    @Nullable
    private SearchMethodEnum searchMethod;

    /**
     * Whether to enable a rerank model to improve search results.
     */
    public static final String SERIALIZED_NAME_RERANKING_ENABLE = "reranking_enable";
    @JsonProperty(SERIALIZED_NAME_RERANKING_ENABLE)
    @Nullable
    private Boolean rerankingEnable;

    @Getter
    @AllArgsConstructor
    public enum RerankingModeEnum {
        RERANKING_MODEL("reranking_model"),
        WEIGHTED_SCORE("weighted_score");

        @JsonValue
        private final String value;

        @JsonCreator
        public static RerankingModeEnum fromValue(String value) {
            for (RerankingModeEnum b : RerankingModeEnum.values()) {
                if (b.value.equalsIgnoreCase(value)) {
                    return b;
                }
            }
            return null;
        }
    }

    /**
     * The reranking mode.
     */
    public static final String SERIALIZED_NAME_RERANKING_MODE = "reranking_mode";
    @JsonProperty(SERIALIZED_NAME_RERANKING_MODE)
    @Nullable
    private RerankingModeEnum rerankingMode = RerankingModeEnum.RERANKING_MODEL;

    /**
     * Configuration for the rerank model.
     */
    public static final String SERIALIZED_NAME_RERANKING_MODEL = "reranking_model";
    @JsonProperty(SERIALIZED_NAME_RERANKING_MODEL)
    @Nullable
    private RetrievalModelRerankingModel rerankingModel;

    /**
     * The number of top matching results to return.
     */
    public static final String SERIALIZED_NAME_TOP_K = "top_k";
    @JsonProperty(SERIALIZED_NAME_TOP_K)
    @Nullable
    private Integer topK;

    /**
     * Whether to apply a score threshold to filter results.
     */
    public static final String SERIALIZED_NAME_SCORE_THRESHOLD_ENABLED = "score_threshold_enabled";
    @JsonProperty(SERIALIZED_NAME_SCORE_THRESHOLD_ENABLED)
    @Nullable
    private Boolean scoreThresholdEnabled;

    /**
     * The minimum score for a result to be included.
     */
    public static final String SERIALIZED_NAME_SCORE_THRESHOLD = "score_threshold";
    @JsonProperty(SERIALIZED_NAME_SCORE_THRESHOLD)
    @Nullable
    private Float scoreThreshold;

    /**
     * The weight of semantic search in a hybrid search mode.
     */
    public static final String SERIALIZED_NAME_WEIGHTS = "weights";
    @JsonProperty(SERIALIZED_NAME_WEIGHTS)
    @Nullable
    private Float weights;

    /**
     * Conditions for filtering results based on metadata.
     */
    public static final String SERIALIZED_NAME_METADATA_FILTERING_CONDITIONS = "metadata_filtering_conditions";
    @JsonProperty(SERIALIZED_NAME_METADATA_FILTERING_CONDITIONS)
    @Nullable
    private RetrieveRequestRetrievalModelAllOfMetadataFilteringConditions metadataFilteringConditions;

}
