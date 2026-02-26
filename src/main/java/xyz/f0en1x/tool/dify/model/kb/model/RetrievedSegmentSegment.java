package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RetrievedSegmentSegment implements Serializable {

    private static final long serialVersionUID = 9019715195477587928L;

    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    public static final String SERIALIZED_NAME_POSITION = "position";
    @JsonProperty(SERIALIZED_NAME_POSITION)
    @Nullable
    private Integer position;

    public static final String SERIALIZED_NAME_DOCUMENT_ID = "document_id";
    @JsonProperty(SERIALIZED_NAME_DOCUMENT_ID)
    @Nullable
    private UUID documentId;

    public static final String SERIALIZED_NAME_CONTENT = "content";
    @JsonProperty(SERIALIZED_NAME_CONTENT)
    @Nullable
    private String content;

    public static final String SERIALIZED_NAME_ANSWER = "answer";
    @JsonProperty(SERIALIZED_NAME_ANSWER)
    @Nullable
    private String answer;

    public static final String SERIALIZED_NAME_WORD_COUNT = "word_count";
    @JsonProperty(SERIALIZED_NAME_WORD_COUNT)
    @Nullable
    private Integer wordCount;

    public static final String SERIALIZED_NAME_TOKENS = "tokens";
    @JsonProperty(SERIALIZED_NAME_TOKENS)
    @Nullable
    private Integer tokens;

    public static final String SERIALIZED_NAME_KEYWORDS = "keywords";
    @JsonProperty(SERIALIZED_NAME_KEYWORDS)
    @Nullable
    private List<String> keywords = new ArrayList<>();

    public static final String SERIALIZED_NAME_INDEX_NODE_ID = "index_node_id";
    @JsonProperty(SERIALIZED_NAME_INDEX_NODE_ID)
    @Nullable
    private String indexNodeId;

    public static final String SERIALIZED_NAME_INDEX_NODE_HASH = "index_node_hash";
    @JsonProperty(SERIALIZED_NAME_INDEX_NODE_HASH)
    @Nullable
    private String indexNodeHash;

    public static final String SERIALIZED_NAME_HIT_COUNT = "hit_count";
    @JsonProperty(SERIALIZED_NAME_HIT_COUNT)
    @Nullable
    private Integer hitCount;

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

    public static final String SERIALIZED_NAME_STATUS = "status";
    @JsonProperty(SERIALIZED_NAME_STATUS)
    @Nullable
    private String status;

    public static final String SERIALIZED_NAME_CREATED_BY = "created_by";
    @JsonProperty(SERIALIZED_NAME_CREATED_BY)
    @Nullable
    private UUID createdBy;

    public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
    @JsonProperty(SERIALIZED_NAME_CREATED_AT)
    @Nullable
    private Long createdAt;

    public static final String SERIALIZED_NAME_INDEXING_AT = "indexing_at";
    @JsonProperty(SERIALIZED_NAME_INDEXING_AT)
    @Nullable
    private Long indexingAt;

    public static final String SERIALIZED_NAME_COMPLETED_AT = "completed_at";
    @JsonProperty(SERIALIZED_NAME_COMPLETED_AT)
    @Nullable
    private Long completedAt;

    public static final String SERIALIZED_NAME_ERROR = "error";
    @JsonProperty(SERIALIZED_NAME_ERROR)
    @Nullable
    private String error;

    public static final String SERIALIZED_NAME_STOPPED_AT = "stopped_at";
    @JsonProperty(SERIALIZED_NAME_STOPPED_AT)
    @Nullable
    private Long stoppedAt;

    public static final String SERIALIZED_NAME_SUMMARY = "summary";
    @JsonProperty(SERIALIZED_NAME_SUMMARY)
    @Nullable
    private String summary;

    public static final String SERIALIZED_NAME_DOCUMENT = "document";
    @JsonProperty(SERIALIZED_NAME_DOCUMENT)
    @Nullable
    private RetrievedSegmentSegmentAllOfDocument document;

    public RetrievedSegmentSegment addKeywordsItem(String keywordsItem) {
        if (this.keywords == null) {
            this.keywords = new ArrayList<>();
        }
        this.keywords.add(keywordsItem);
        return this;
    }

}
