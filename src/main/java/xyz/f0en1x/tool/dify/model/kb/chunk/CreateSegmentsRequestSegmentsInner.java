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
 * CreateSegmentsRequestSegmentsInner
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class CreateSegmentsRequestSegmentsInner implements Serializable {

    private static final long serialVersionUID = 8632466940842250490L;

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

    public CreateSegmentsRequestSegmentsInner addKeywordsItem(String keywordsItem) {
        if (this.keywords == null) {
            this.keywords = new ArrayList<>();
        }
        this.keywords.add(keywordsItem);
        return this;
    }

}
