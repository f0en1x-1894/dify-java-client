package xyz.f0en1x.tool.dify.model.kb.chunk;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * SegmentDetailResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class SegmentDetailResponse implements Serializable {

    private static final long serialVersionUID = -4211562907427777097L;

    /**
     * Detailed information about the segment.
     */
    public static final String SERIALIZED_NAME_DATA = "data";
    @JsonProperty(SERIALIZED_NAME_DATA)
    @Nullable
    private Segment data;

    /**
     * The format of the indexed content.
     */
    public static final String SERIALIZED_NAME_DOC_FORM = "doc_form";
    @JsonProperty(SERIALIZED_NAME_DOC_FORM)
    @Nullable
    private String docForm;

}
