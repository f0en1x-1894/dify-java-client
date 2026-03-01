package xyz.f0en1x.tool.dify.model.kb.document;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * Rules for segmenting parent chunks into smaller child chunks (for hierarchical mode).
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class SubChunkSegmentationRule implements Serializable {

    private static final long serialVersionUID = 8633213619157993948L;

    /**
     * The delimiter for sub-chunking.
     */
    public static final String SERIALIZED_NAME_SEPARATOR = "separator";
    @JsonProperty(SERIALIZED_NAME_SEPARATOR)
    @Nullable
    private String separator;

    /**
     * The maximum token length for a sub-chunk.
     */
    public static final String SERIALIZED_NAME_MAX_TOKENS = "max_tokens";
    @JsonProperty(SERIALIZED_NAME_MAX_TOKENS)
    @Nullable
    private Integer maxTokens;

    /**
     * The number of overlapping tokens between adjacent sub-chunks.
     */
    public static final String SERIALIZED_NAME_CHUNK_OVERLAP = "chunk_overlap";
    @JsonProperty(SERIALIZED_NAME_CHUNK_OVERLAP)
    @Nullable
    private Integer chunkOverlap;

}
