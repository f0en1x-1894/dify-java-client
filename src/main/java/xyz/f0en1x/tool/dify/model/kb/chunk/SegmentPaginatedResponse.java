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
 * SegmentPaginatedResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class SegmentPaginatedResponse implements Serializable {

    private static final long serialVersionUID = -8497852911850021334L;

    /**
     * A list of segments.
     */
    public static final String SERIALIZED_NAME_DATA = "data";
    @JsonProperty(SERIALIZED_NAME_DATA)
    @Nullable
    private List<Segment> data = new ArrayList<>();

    /**
     * The format of the indexed content.
     */
    public static final String SERIALIZED_NAME_DOC_FORM = "doc_form";
    @JsonProperty(SERIALIZED_NAME_DOC_FORM)
    @Nullable
    private String docForm;

    /**
     * Whether there are more segments to retrieve.
     */
    public static final String SERIALIZED_NAME_HAS_MORE = "has_more";
    @JsonProperty(SERIALIZED_NAME_HAS_MORE)
    @Nullable
    private Boolean hasMore;

    /**
     * Number of items to return per page.
     */
    public static final String SERIALIZED_NAME_LIMIT = "limit";
    @JsonProperty(SERIALIZED_NAME_LIMIT)
    @Nullable
    private Integer limit;

    /**
     * Total number of segments.
     */
    public static final String SERIALIZED_NAME_TOTAL = "total";
    @JsonProperty(SERIALIZED_NAME_TOTAL)
    @Nullable
    private Integer total;

    /**
     * Page number for pagination.
     */
    public static final String SERIALIZED_NAME_PAGE = "page";
    @JsonProperty(SERIALIZED_NAME_PAGE)
    @Nullable
    private Integer page;

    public SegmentPaginatedResponse addDataItem(Segment dataItem) {
        if (this.data == null) {
            this.data = new ArrayList<>();
        }
        this.data.add(dataItem);
        return this;
    }

}
