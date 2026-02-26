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
 * IndexingStatus
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class IndexingStatus implements Serializable {

    private static final long serialVersionUID = -6218401934244221204L;

    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    public static final String SERIALIZED_NAME_INDEXING_STATUS = "indexing_status";
    @JsonProperty(SERIALIZED_NAME_INDEXING_STATUS)
    @Nullable
    private String indexingStatus;

    public static final String SERIALIZED_NAME_PROCESSING_STARTED_AT = "processing_started_at";
    @JsonProperty(SERIALIZED_NAME_PROCESSING_STARTED_AT)
    @Nullable
    private Float processingStartedAt;

    public static final String SERIALIZED_NAME_PARSING_COMPLETED_AT = "parsing_completed_at";
    @JsonProperty(SERIALIZED_NAME_PARSING_COMPLETED_AT)
    @Nullable
    private Float parsingCompletedAt;

    public static final String SERIALIZED_NAME_CLEANING_COMPLETED_AT = "cleaning_completed_at";
    @JsonProperty(SERIALIZED_NAME_CLEANING_COMPLETED_AT)
    @Nullable
    private Float cleaningCompletedAt;

    public static final String SERIALIZED_NAME_SPLITTING_COMPLETED_AT = "splitting_completed_at";
    @JsonProperty(SERIALIZED_NAME_SPLITTING_COMPLETED_AT)
    @Nullable
    private Float splittingCompletedAt;

    public static final String SERIALIZED_NAME_COMPLETED_AT = "completed_at";
    @JsonProperty(SERIALIZED_NAME_COMPLETED_AT)
    @Nullable
    private Float completedAt;

    public static final String SERIALIZED_NAME_PAUSED_AT = "paused_at";
    @JsonProperty(SERIALIZED_NAME_PAUSED_AT)
    @Nullable
    private Float pausedAt;

    public static final String SERIALIZED_NAME_ERROR = "error";
    @JsonProperty(SERIALIZED_NAME_ERROR)
    @Nullable
    private String error;

    public static final String SERIALIZED_NAME_STOPPED_AT = "stopped_at";
    @JsonProperty(SERIALIZED_NAME_STOPPED_AT)
    @Nullable
    private Float stoppedAt;

    public static final String SERIALIZED_NAME_COMPLETED_SEGMENTS = "completed_segments";
    @JsonProperty(SERIALIZED_NAME_COMPLETED_SEGMENTS)
    @Nullable
    private Integer completedSegments;

    public static final String SERIALIZED_NAME_TOTAL_SEGMENTS = "total_segments";
    @JsonProperty(SERIALIZED_NAME_TOTAL_SEGMENTS)
    @Nullable
    private Integer totalSegments;

}
