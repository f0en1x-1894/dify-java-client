package xyz.f0en1x.tool.dify.model.kb.dataset;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import xyz.f0en1x.tool.dify.model.kb.common.SummaryIndexSetting;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.UUID;

/**
 * Dataset
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class Dataset implements Serializable {

    private static final long serialVersionUID = 938287341338546341L;

    /**
     * The unique identifier of the knowledge base.
     */
    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    /**
     * Name of the knowledge base.
     */
    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    /**
     * Description of the knowledge base.
     */
    public static final String SERIALIZED_NAME_DESCRIPTION = "description";
    @JsonProperty(SERIALIZED_NAME_DESCRIPTION)
    @Nullable
    private String description;

    /**
     * The provider of the knowledge base.
     */
    public static final String SERIALIZED_NAME_PROVIDER = "provider";
    @JsonProperty(SERIALIZED_NAME_PROVIDER)
    @Nullable
    private String provider;

    /**
     * Access permissions for the knowledge base.
     */
    public static final String SERIALIZED_NAME_PERMISSION = "permission";
    @JsonProperty(SERIALIZED_NAME_PERMISSION)
    @Nullable
    private String permission;

    /**
     * The data source type.
     */
    public static final String SERIALIZED_NAME_DATA_SOURCE_TYPE = "data_source_type";
    @JsonProperty(SERIALIZED_NAME_DATA_SOURCE_TYPE)
    @Nullable
    private String dataSourceType;

    /**
     * The indexing technique to use.
     */
    public static final String SERIALIZED_NAME_INDEXING_TECHNIQUE = "indexing_technique";
    @JsonProperty(SERIALIZED_NAME_INDEXING_TECHNIQUE)
    @Nullable
    private String indexingTechnique;

    /**
     * Number of apps using the knowledge base.
     */
    public static final String SERIALIZED_NAME_APP_COUNT = "app_count";
    @JsonProperty(SERIALIZED_NAME_APP_COUNT)
    @Nullable
    private Integer appCount;

    /**
     * Number of documents in the knowledge base.
     */
    public static final String SERIALIZED_NAME_DOCUMENT_COUNT = "document_count";
    @JsonProperty(SERIALIZED_NAME_DOCUMENT_COUNT)
    @Nullable
    private Integer documentCount;

    /**
     * Total word count of all documents in the knowledge base.
     */
    public static final String SERIALIZED_NAME_WORD_COUNT = "word_count";
    @JsonProperty(SERIALIZED_NAME_WORD_COUNT)
    @Nullable
    private Integer wordCount;

    /**
     * The user ID who created the knowledge base.
     */
    public static final String SERIALIZED_NAME_CREATED_BY = "created_by";
    @JsonProperty(SERIALIZED_NAME_CREATED_BY)
    @Nullable
    private UUID createdBy;

    /**
     * The timestamp when the knowledge base was created.
     */
    public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
    @JsonProperty(SERIALIZED_NAME_CREATED_AT)
    @Nullable
    private Long createdAt;

    /**
     * The user ID who last updated the knowledge base.
     */
    public static final String SERIALIZED_NAME_UPDATED_BY = "updated_by";
    @JsonProperty(SERIALIZED_NAME_UPDATED_BY)
    @Nullable
    private UUID updatedBy;

    /**
     * The timestamp when the knowledge base was last updated.
     */
    public static final String SERIALIZED_NAME_UPDATED_AT = "updated_at";
    @JsonProperty(SERIALIZED_NAME_UPDATED_AT)
    @Nullable
    private Long updatedAt;

    /**
     * Name of the embedding model.
     */
    public static final String SERIALIZED_NAME_EMBEDDING_MODEL = "embedding_model";
    @JsonProperty(SERIALIZED_NAME_EMBEDDING_MODEL)
    @Nullable
    private String embeddingModel;

    /**
     * Provider of the embedding model.
     */
    public static final String SERIALIZED_NAME_EMBEDDING_MODEL_PROVIDER = "embedding_model_provider";
    @JsonProperty(SERIALIZED_NAME_EMBEDDING_MODEL_PROVIDER)
    @Nullable
    private String embeddingModelProvider;

    /**
     * Whether the embedding model is available.
     */
    public static final String SERIALIZED_NAME_EMBEDDING_AVAILABLE = "embedding_available";
    @JsonProperty(SERIALIZED_NAME_EMBEDDING_AVAILABLE)
    @Nullable
    private Boolean embeddingAvailable;

    /**
     * Summary Auto-Gen configurations for this dataset.
     */
    public static final String SERIALIZED_NAME_SUMMARY_INDEX_SETTING = "summary_index_setting";
    @JsonProperty(SERIALIZED_NAME_SUMMARY_INDEX_SETTING)
    @Nullable
    private SummaryIndexSetting summaryIndexSetting;

}
