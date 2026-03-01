package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RetrievedSegment implements Serializable {

    private static final long serialVersionUID = -2454691229706881932L;

    /**
     * The retrieved segment.
     */
    public static final String SERIALIZED_NAME_SEGMENT = "segment";
    @JsonProperty(SERIALIZED_NAME_SEGMENT)
    @Nullable
    private RetrievedSegmentSegment segment;

    /**
     * The relevance score of the segment.
     */
    public static final String SERIALIZED_NAME_SCORE = "score";
    @JsonProperty(SERIALIZED_NAME_SCORE)
    @Nullable
    private Float score;

}
