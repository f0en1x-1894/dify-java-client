package xyz.f0en1x.tool.dify.model.kb.meta;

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
 * QueryDatasetTags200Response
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class QueryDatasetTags200Response implements Serializable {

    private static final long serialVersionUID = -1595229680845891306L;

    /**
     * A list of tags bound to the dataset.
     */
    public static final String SERIALIZED_NAME_DATA = "data";
    @JsonProperty(SERIALIZED_NAME_DATA)
    @Nullable
    private List<QueryDatasetTags200ResponseDataInner> data = new ArrayList<>();

    /**
     * Total number of tags.
     */
    public static final String SERIALIZED_NAME_TOTAL = "total";
    @JsonProperty(SERIALIZED_NAME_TOTAL)
    @Nullable
    private Integer total;

    public QueryDatasetTags200Response addDataItem(QueryDatasetTags200ResponseDataInner dataItem) {
        if (this.data == null) {
            this.data = new ArrayList<>();
        }
        this.data.add(dataItem);
        return this;
    }

}
