package xyz.f0en1x.tool.dify.model.kb.chunk;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * CreateSegmentsRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class CreateSegmentsRequest implements Serializable {

    private static final long serialVersionUID = 2365548802547078644L;

    /**
     * The list of segments to create.
     */
    public static final String SERIALIZED_NAME_SEGMENTS = "segments";
    @JsonProperty(SERIALIZED_NAME_SEGMENTS)
    @Nullable
    private List<CreateSegmentsRequestSegmentsInner> segments = new ArrayList<>();

    public CreateSegmentsRequest addSegmentsItem(CreateSegmentsRequestSegmentsInner segmentsItem) {
        if (this.segments == null) {
            this.segments = new ArrayList<>();
        }
        this.segments.add(segmentsItem);
        return this;
    }

}
