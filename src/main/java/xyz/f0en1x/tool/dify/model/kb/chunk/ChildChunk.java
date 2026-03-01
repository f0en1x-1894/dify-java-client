package xyz.f0en1x.tool.dify.model.kb.chunk;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.UUID;

/**
 * Represents a child chunk in a hierarchical segmentation.
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChildChunk implements Serializable {

    private static final long serialVersionUID = -1611391762293964401L;

    /**
     * The unique identifier of the child chunk.
     */
    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    /**
     * The ID of the parent segment.
     */
    public static final String SERIALIZED_NAME_SEGMENT_ID = "segment_id";
    @JsonProperty(SERIALIZED_NAME_SEGMENT_ID)
    @Nullable
    private UUID segmentId;

    /**
     * The content of the child chunk.
     */
    public static final String SERIALIZED_NAME_CONTENT = "content";
    @JsonProperty(SERIALIZED_NAME_CONTENT)
    @Nullable
    private String content;

    /**
     * The word count of the child chunk.
     */
    public static final String SERIALIZED_NAME_WORD_COUNT = "word_count";
    @JsonProperty(SERIALIZED_NAME_WORD_COUNT)
    @Nullable
    private Integer wordCount;

    /**
     * The number of tokens in the child chunk.
     */
    public static final String SERIALIZED_NAME_TOKENS = "tokens";
    @JsonProperty(SERIALIZED_NAME_TOKENS)
    @Nullable
    private Integer tokens;

    /**
     * The ID of the index node.
     */
    public static final String SERIALIZED_NAME_INDEX_NODE_ID = "index_node_id";
    @JsonProperty(SERIALIZED_NAME_INDEX_NODE_ID)
    @Nullable
    private String indexNodeId;

    /**
     * The hash of the index node.
     */
    public static final String SERIALIZED_NAME_INDEX_NODE_HASH = "index_node_hash";
    @JsonProperty(SERIALIZED_NAME_INDEX_NODE_HASH)
    @Nullable
    private String indexNodeHash;

    /**
     * The indexing status of the child chunk.
     */
    public static final String SERIALIZED_NAME_STATUS = "status";
    @JsonProperty(SERIALIZED_NAME_STATUS)
    @Nullable
    private String status;

    /**
     * The user ID who created the child chunk.
     */
    public static final String SERIALIZED_NAME_CREATED_BY = "created_by";
    @JsonProperty(SERIALIZED_NAME_CREATED_BY)
    @Nullable
    private UUID createdBy;

    /**
     * The timestamp when the child chunk was created.
     */
    public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
    @JsonProperty(SERIALIZED_NAME_CREATED_AT)
    @Nullable
    private Long createdAt;

    /**
     * The timestamp when indexing started.
     */
    public static final String SERIALIZED_NAME_INDEXING_AT = "indexing_at";
    @JsonProperty(SERIALIZED_NAME_INDEXING_AT)
    @Nullable
    private Long indexingAt;

    /**
     * The timestamp when indexing completed.
     */
    public static final String SERIALIZED_NAME_COMPLETED_AT = "completed_at";
    @JsonProperty(SERIALIZED_NAME_COMPLETED_AT)
    @Nullable
    private Long completedAt;

    /**
     * Error message if indexing failed.
     */
    public static final String SERIALIZED_NAME_ERROR = "error";
    @JsonProperty(SERIALIZED_NAME_ERROR)
    @Nullable
    private String error;

    /**
     * The timestamp when indexing was stopped.
     */
    public static final String SERIALIZED_NAME_STOPPED_AT = "stopped_at";
    @JsonProperty(SERIALIZED_NAME_STOPPED_AT)
    @Nullable
    private Long stoppedAt;

}
