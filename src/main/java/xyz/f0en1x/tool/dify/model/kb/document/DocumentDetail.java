package xyz.f0en1x.tool.dify.model.kb.document;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.UUID;

/**
 * DocumentDetail
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class DocumentDetail implements Serializable {

    private static final long serialVersionUID = -1861663538742022934L;

    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    public static final String SERIALIZED_NAME_POSITION = "position";
    @JsonProperty(SERIALIZED_NAME_POSITION)
    @Nullable
    private Integer position;

    public static final String SERIALIZED_NAME_DATA_SOURCE_TYPE = "data_source_type";
    @JsonProperty(SERIALIZED_NAME_DATA_SOURCE_TYPE)
    @Nullable
    private String dataSourceType;

    public static final String SERIALIZED_NAME_DATA_SOURCE_INFO = "data_source_info";
    @JsonProperty(SERIALIZED_NAME_DATA_SOURCE_INFO)
    @Nullable
    private Object dataSourceInfo;

    public static final String SERIALIZED_NAME_DATASET_PROCESS_RULE_ID = "dataset_process_rule_id";
    @JsonProperty(SERIALIZED_NAME_DATASET_PROCESS_RULE_ID)
    @Nullable
    private UUID datasetProcessRuleId;

    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    public static final String SERIALIZED_NAME_CREATED_FROM = "created_from";
    @JsonProperty(SERIALIZED_NAME_CREATED_FROM)
    @Nullable
    private String createdFrom;

    public static final String SERIALIZED_NAME_CREATED_BY = "created_by";
    @JsonProperty(SERIALIZED_NAME_CREATED_BY)
    @Nullable
    private UUID createdBy;

    public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
    @JsonProperty(SERIALIZED_NAME_CREATED_AT)
    @Nullable
    private Long createdAt;

    public static final String SERIALIZED_NAME_TOKENS = "tokens";
    @JsonProperty(SERIALIZED_NAME_TOKENS)
    @Nullable
    private Integer tokens;

    public static final String SERIALIZED_NAME_INDEXING_STATUS = "indexing_status";
    @JsonProperty(SERIALIZED_NAME_INDEXING_STATUS)
    @Nullable
    private String indexingStatus;

    public static final String SERIALIZED_NAME_ERROR = "error";
    @JsonProperty(SERIALIZED_NAME_ERROR)
    @Nullable
    private String error;

    public static final String SERIALIZED_NAME_ENABLED = "enabled";
    @JsonProperty(SERIALIZED_NAME_ENABLED)
    @Nullable
    private Boolean enabled;

    public static final String SERIALIZED_NAME_DISABLED_AT = "disabled_at";
    @JsonProperty(SERIALIZED_NAME_DISABLED_AT)
    @Nullable
    private Long disabledAt;

    public static final String SERIALIZED_NAME_DISABLED_BY = "disabled_by";
    @JsonProperty(SERIALIZED_NAME_DISABLED_BY)
    @Nullable
    private UUID disabledBy;

    public static final String SERIALIZED_NAME_ARCHIVED = "archived";
    @JsonProperty(SERIALIZED_NAME_ARCHIVED)
    @Nullable
    private Boolean archived;

    public static final String SERIALIZED_NAME_DISPLAY_STATUS = "display_status";
    @JsonProperty(SERIALIZED_NAME_DISPLAY_STATUS)
    @Nullable
    private String displayStatus;

    public static final String SERIALIZED_NAME_WORD_COUNT = "word_count";
    @JsonProperty(SERIALIZED_NAME_WORD_COUNT)
    @Nullable
    private Integer wordCount;

    public static final String SERIALIZED_NAME_HIT_COUNT = "hit_count";
    @JsonProperty(SERIALIZED_NAME_HIT_COUNT)
    @Nullable
    private Integer hitCount;

    public static final String SERIALIZED_NAME_DOC_FORM = "doc_form";
    @JsonProperty(SERIALIZED_NAME_DOC_FORM)
    @Nullable
    private String docForm;

    public static final String SERIALIZED_NAME_DATASET_PROCESS_RULE = "dataset_process_rule";
    @JsonProperty(SERIALIZED_NAME_DATASET_PROCESS_RULE)
    @Nullable
    private ProcessRule datasetProcessRule;

    public static final String SERIALIZED_NAME_DOCUMENT_PROCESS_RULE = "document_process_rule";
    @JsonProperty(SERIALIZED_NAME_DOCUMENT_PROCESS_RULE)
    @Nullable
    private DocumentDetailAllOfDocumentProcessRule documentProcessRule;

    public static final String SERIALIZED_NAME_INDEXING_LATENCY = "indexing_latency";
    @JsonProperty(SERIALIZED_NAME_INDEXING_LATENCY)
    @Nullable
    private Float indexingLatency;

    public static final String SERIALIZED_NAME_SEGMENT_COUNT = "segment_count";
    @JsonProperty(SERIALIZED_NAME_SEGMENT_COUNT)
    @Nullable
    private Integer segmentCount;

    public static final String SERIALIZED_NAME_AVERAGE_SEGMENT_LENGTH = "average_segment_length";
    @JsonProperty(SERIALIZED_NAME_AVERAGE_SEGMENT_LENGTH)
    @Nullable
    private Integer averageSegmentLength;

    public static final String SERIALIZED_NAME_DOC_LANGUAGE = "doc_language";
    @JsonProperty(SERIALIZED_NAME_DOC_LANGUAGE)
    @Nullable
    private String docLanguage;

}
