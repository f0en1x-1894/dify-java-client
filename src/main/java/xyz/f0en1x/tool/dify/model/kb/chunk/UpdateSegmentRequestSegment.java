package xyz.f0en1x.tool.dify.model.kb.chunk;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * UpdateSegmentRequestSegment
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UpdateSegmentRequestSegment implements Serializable {

    private static final long serialVersionUID = -7170810754379404832L;

    /**
     * The text content of the chunk (or question in Q&amp;A mode).
     */
    public static final String SERIALIZED_NAME_CONTENT = "content";
    @JsonProperty(SERIALIZED_NAME_CONTENT)
    @Nonnull
    private String content;

    /**
     * The answer content, required if the document is in Q&amp;A mode.
     */
    public static final String SERIALIZED_NAME_ANSWER = "answer";
    @JsonProperty(SERIALIZED_NAME_ANSWER)
    @Nullable
    private String answer;

    /**
     * Keywords associated with the chunk.
     */
    public static final String SERIALIZED_NAME_KEYWORDS = "keywords";
    @JsonProperty(SERIALIZED_NAME_KEYWORDS)
    @Nullable
    private List<String> keywords = new ArrayList<>();

    /**
     * The summary of the segment.
     */
    public static final String SERIALIZED_NAME_SUMMARY = "summary";
    @JsonProperty(SERIALIZED_NAME_SUMMARY)
    @Nullable
    private String summary;

    /**
     * Whether the segment is enabled.
     */
    public static final String SERIALIZED_NAME_ENABLED = "enabled";
    @JsonProperty(SERIALIZED_NAME_ENABLED)
    @Nullable
    private Boolean enabled;

    /**
     * Whether to regenerate child chunks (hierarchical mode).
     */
    public static final String SERIALIZED_NAME_REGENERATE_CHILD_CHUNKS = "regenerate_child_chunks";
    @JsonProperty(SERIALIZED_NAME_REGENERATE_CHILD_CHUNKS)
    @Nullable
    private Boolean regenerateChildChunks;

    public UpdateSegmentRequestSegment addKeywordsItem(String keywordsItem) {
        if (this.keywords == null) {
            this.keywords = new ArrayList<>();
        }
        this.keywords.add(keywordsItem);
        return this;
    }

}
