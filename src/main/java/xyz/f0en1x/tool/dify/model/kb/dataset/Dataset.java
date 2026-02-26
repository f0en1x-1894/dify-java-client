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

    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    public static final String SERIALIZED_NAME_DESCRIPTION = "description";
    @JsonProperty(SERIALIZED_NAME_DESCRIPTION)
    @Nullable
    private String description;

    public static final String SERIALIZED_NAME_PROVIDER = "provider";
    @JsonProperty(SERIALIZED_NAME_PROVIDER)
    @Nullable
    private String provider;

    public static final String SERIALIZED_NAME_PERMISSION = "permission";
    @JsonProperty(SERIALIZED_NAME_PERMISSION)
    @Nullable
    private String permission;

    public static final String SERIALIZED_NAME_DATA_SOURCE_TYPE = "data_source_type";
    @JsonProperty(SERIALIZED_NAME_DATA_SOURCE_TYPE)
    @Nullable
    private String dataSourceType;

    public static final String SERIALIZED_NAME_INDEXING_TECHNIQUE = "indexing_technique";
    @JsonProperty(SERIALIZED_NAME_INDEXING_TECHNIQUE)
    @Nullable
    private String indexingTechnique;

    public static final String SERIALIZED_NAME_APP_COUNT = "app_count";
    @JsonProperty(SERIALIZED_NAME_APP_COUNT)
    @Nullable
    private Integer appCount;

    public static final String SERIALIZED_NAME_DOCUMENT_COUNT = "document_count";
    @JsonProperty(SERIALIZED_NAME_DOCUMENT_COUNT)
    @Nullable
    private Integer documentCount;

    public static final String SERIALIZED_NAME_WORD_COUNT = "word_count";
    @JsonProperty(SERIALIZED_NAME_WORD_COUNT)
    @Nullable
    private Integer wordCount;

    public static final String SERIALIZED_NAME_CREATED_BY = "created_by";
    @JsonProperty(SERIALIZED_NAME_CREATED_BY)
    @Nullable
    private UUID createdBy;

    public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
    @JsonProperty(SERIALIZED_NAME_CREATED_AT)
    @Nullable
    private Long createdAt;

    public static final String SERIALIZED_NAME_UPDATED_BY = "updated_by";
    @JsonProperty(SERIALIZED_NAME_UPDATED_BY)
    @Nullable
    private UUID updatedBy;

    public static final String SERIALIZED_NAME_UPDATED_AT = "updated_at";
    @JsonProperty(SERIALIZED_NAME_UPDATED_AT)
    @Nullable
    private Long updatedAt;

    public static final String SERIALIZED_NAME_EMBEDDING_MODEL = "embedding_model";
    @JsonProperty(SERIALIZED_NAME_EMBEDDING_MODEL)
    @Nullable
    private String embeddingModel;

    public static final String SERIALIZED_NAME_EMBEDDING_MODEL_PROVIDER = "embedding_model_provider";
    @JsonProperty(SERIALIZED_NAME_EMBEDDING_MODEL_PROVIDER)
    @Nullable
    private String embeddingModelProvider;

    public static final String SERIALIZED_NAME_EMBEDDING_AVAILABLE = "embedding_available";
    @JsonProperty(SERIALIZED_NAME_EMBEDDING_AVAILABLE)
    @Nullable
    private Boolean embeddingAvailable;

    public static final String SERIALIZED_NAME_SUMMARY_INDEX_SETTING = "summary_index_setting";
    @JsonProperty(SERIALIZED_NAME_SUMMARY_INDEX_SETTING)
    @Nullable
    private SummaryIndexSetting summaryIndexSetting;

}
