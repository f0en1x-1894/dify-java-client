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

    /**
     * The unique identifier of the document.
     */
    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    /**
     * The position of the document in the list.
     */
    public static final String SERIALIZED_NAME_POSITION = "position";
    @JsonProperty(SERIALIZED_NAME_POSITION)
    @Nullable
    private Integer position;

    /**
     * The type of data source.
     */
    public static final String SERIALIZED_NAME_DATA_SOURCE_TYPE = "data_source_type";
    @JsonProperty(SERIALIZED_NAME_DATA_SOURCE_TYPE)
    @Nullable
    private String dataSourceType;

    /**
     * Additional information about the data source.
     */
    public static final String SERIALIZED_NAME_DATA_SOURCE_INFO = "data_source_info";
    @JsonProperty(SERIALIZED_NAME_DATA_SOURCE_INFO)
    @Nullable
    private Object dataSourceInfo;

    /**
     * The ID of the dataset processing rule.
     */
    public static final String SERIALIZED_NAME_DATASET_PROCESS_RULE_ID = "dataset_process_rule_id";
    @JsonProperty(SERIALIZED_NAME_DATASET_PROCESS_RULE_ID)
    @Nullable
    private UUID datasetProcessRuleId;

    /**
     * Name of the document.
     */
    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    /**
     * The source from which the document was created.
     */
    public static final String SERIALIZED_NAME_CREATED_FROM = "created_from";
    @JsonProperty(SERIALIZED_NAME_CREATED_FROM)
    @Nullable
    private String createdFrom;

    /**
     * The user ID who created the document.
     */
    public static final String SERIALIZED_NAME_CREATED_BY = "created_by";
    @JsonProperty(SERIALIZED_NAME_CREATED_BY)
    @Nullable
    private UUID createdBy;

    /**
     * The timestamp when the document was created.
     */
    public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
    @JsonProperty(SERIALIZED_NAME_CREATED_AT)
    @Nullable
    private Long createdAt;

    /**
     * The number of tokens in the document.
     */
    public static final String SERIALIZED_NAME_TOKENS = "tokens";
    @JsonProperty(SERIALIZED_NAME_TOKENS)
    @Nullable
    private Integer tokens;

    /**
     * The indexing status of the document.
     */
    public static final String SERIALIZED_NAME_INDEXING_STATUS = "indexing_status";
    @JsonProperty(SERIALIZED_NAME_INDEXING_STATUS)
    @Nullable
    private String indexingStatus;

    /**
     * Error message if indexing failed.
     */
    public static final String SERIALIZED_NAME_ERROR = "error";
    @JsonProperty(SERIALIZED_NAME_ERROR)
    @Nullable
    private String error;

    /**
     * Whether the document is enabled.
     */
    public static final String SERIALIZED_NAME_ENABLED = "enabled";
    @JsonProperty(SERIALIZED_NAME_ENABLED)
    @Nullable
    private Boolean enabled;

    /**
     * The timestamp when the document was disabled.
     */
    public static final String SERIALIZED_NAME_DISABLED_AT = "disabled_at";
    @JsonProperty(SERIALIZED_NAME_DISABLED_AT)
    @Nullable
    private Long disabledAt;

    /**
     * The user ID who disabled the document.
     */
    public static final String SERIALIZED_NAME_DISABLED_BY = "disabled_by";
    @JsonProperty(SERIALIZED_NAME_DISABLED_BY)
    @Nullable
    private UUID disabledBy;

    /**
     * Whether the document is archived.
     */
    public static final String SERIALIZED_NAME_ARCHIVED = "archived";
    @JsonProperty(SERIALIZED_NAME_ARCHIVED)
    @Nullable
    private Boolean archived;

    /**
     * The display status of the document.
     */
    public static final String SERIALIZED_NAME_DISPLAY_STATUS = "display_status";
    @JsonProperty(SERIALIZED_NAME_DISPLAY_STATUS)
    @Nullable
    private String displayStatus;

    /**
     * The word count of the document.
     */
    public static final String SERIALIZED_NAME_WORD_COUNT = "word_count";
    @JsonProperty(SERIALIZED_NAME_WORD_COUNT)
    @Nullable
    private Integer wordCount;

    /**
     * The number of times the document has been retrieved.
     */
    public static final String SERIALIZED_NAME_HIT_COUNT = "hit_count";
    @JsonProperty(SERIALIZED_NAME_HIT_COUNT)
    @Nullable
    private Integer hitCount;

    /**
     * The format of the indexed content.
     */
    public static final String SERIALIZED_NAME_DOC_FORM = "doc_form";
    @JsonProperty(SERIALIZED_NAME_DOC_FORM)
    @Nullable
    private String docForm;

    /**
     * The dataset processing rule.
     */
    public static final String SERIALIZED_NAME_DATASET_PROCESS_RULE = "dataset_process_rule";
    @JsonProperty(SERIALIZED_NAME_DATASET_PROCESS_RULE)
    @Nullable
    private ProcessRule datasetProcessRule;

    /**
     * The document processing rule.
     */
    public static final String SERIALIZED_NAME_DOCUMENT_PROCESS_RULE = "document_process_rule";
    @JsonProperty(SERIALIZED_NAME_DOCUMENT_PROCESS_RULE)
    @Nullable
    private DocumentDetailAllOfDocumentProcessRule documentProcessRule;

    /**
     * The indexing latency in seconds.
     */
    public static final String SERIALIZED_NAME_INDEXING_LATENCY = "indexing_latency";
    @JsonProperty(SERIALIZED_NAME_INDEXING_LATENCY)
    @Nullable
    private Float indexingLatency;

    /**
     * The number of segments in the document.
     */
    public static final String SERIALIZED_NAME_SEGMENT_COUNT = "segment_count";
    @JsonProperty(SERIALIZED_NAME_SEGMENT_COUNT)
    @Nullable
    private Integer segmentCount;

    /**
     * The average length of segments in the document.
     */
    public static final String SERIALIZED_NAME_AVERAGE_SEGMENT_LENGTH = "average_segment_length";
    @JsonProperty(SERIALIZED_NAME_AVERAGE_SEGMENT_LENGTH)
    @Nullable
    private Integer averageSegmentLength;

    /**
     * Language of the document.
     */
    public static final String SERIALIZED_NAME_DOC_LANGUAGE = "doc_language";
    @JsonProperty(SERIALIZED_NAME_DOC_LANGUAGE)
    @Nullable
    private String docLanguage;

}
