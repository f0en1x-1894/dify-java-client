package xyz.f0en1x.tool.dify.model.kb.document;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * Rules for segmenting document content into chunks.
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class SegmentationRule implements Serializable {

    private static final long serialVersionUID = 5534864759691414316L;

    /**
     * The custom delimiter used to separate segments.
     */
    public static final String SERIALIZED_NAME_SEPARATOR = "separator";
    @JsonProperty(SERIALIZED_NAME_SEPARATOR)
    @Nullable
    private String separator;

    /**
     * The maximum number of tokens allowed in a single segment.
     */
    public static final String SERIALIZED_NAME_MAX_TOKENS = "max_tokens";
    @JsonProperty(SERIALIZED_NAME_MAX_TOKENS)
    @Nullable
    private Integer maxTokens;

}
