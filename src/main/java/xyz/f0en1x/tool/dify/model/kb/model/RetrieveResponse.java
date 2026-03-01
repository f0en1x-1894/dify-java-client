package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RetrieveResponse implements Serializable {

    private static final long serialVersionUID = 4197353411888123082L;

    /**
     * The query object.
     */
    public static final String SERIALIZED_NAME_QUERY = "query";
    @JsonProperty(SERIALIZED_NAME_QUERY)
    @Nullable
    private RetrieveResponseQuery query;

    /**
     * List of retrieved segments.
     */
    public static final String SERIALIZED_NAME_RECORDS = "records";
    @JsonProperty(SERIALIZED_NAME_RECORDS)
    @Nullable
    private List<RetrievedSegment> records = new ArrayList<>();

    public RetrieveResponse addRecordsItem(RetrievedSegment recordsItem) {
        if (this.records == null) {
            this.records = new ArrayList<>();
        }
        this.records.add(recordsItem);
        return this;
    }
}
