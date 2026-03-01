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
 * ChildChunkListResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChildChunkListResponse implements Serializable {

    private static final long serialVersionUID = 8852436144504010054L;

    /**
     * A list of child chunks.
     */
    public static final String SERIALIZED_NAME_DATA = "data";
    @JsonProperty(SERIALIZED_NAME_DATA)
    @Nullable
    private List<ChildChunk> data = new ArrayList<>();

    /**
     * Total number of child chunks.
     */
    public static final String SERIALIZED_NAME_TOTAL = "total";
    @JsonProperty(SERIALIZED_NAME_TOTAL)
    @Nullable
    private Integer total;

    /**
     * Total number of pages.
     */
    public static final String SERIALIZED_NAME_TOTAL_PAGES = "total_pages";
    @JsonProperty(SERIALIZED_NAME_TOTAL_PAGES)
    @Nullable
    private Integer totalPages;

    /**
     * Page number for pagination.
     */
    public static final String SERIALIZED_NAME_PAGE = "page";
    @JsonProperty(SERIALIZED_NAME_PAGE)
    @Nullable
    private Integer page;

    /**
     * Number of items to return per page.
     */
    public static final String SERIALIZED_NAME_LIMIT = "limit";
    @JsonProperty(SERIALIZED_NAME_LIMIT)
    @Nullable
    private Integer limit;

    public ChildChunkListResponse addDataItem(ChildChunk dataItem) {
        if (this.data == null) {
            this.data = new ArrayList<>();
        }
        this.data.add(dataItem);
        return this;
    }

}
