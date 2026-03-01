package xyz.f0en1x.tool.dify.model.kb.chunk;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * UpdateSegmentRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UpdateSegmentRequest implements Serializable {

    private static final long serialVersionUID = -2855496375465992565L;

    /**
     * The segment data to update.
     */
    public static final String SERIALIZED_NAME_SEGMENT = "segment";
    @JsonProperty(SERIALIZED_NAME_SEGMENT)
    @Nullable
    private UpdateSegmentRequestSegment segment;

}
