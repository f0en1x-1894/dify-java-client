package xyz.f0en1x.tool.dify.model.kb.document;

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
 * GetDocumentIndexingStatus200Response
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class GetDocumentIndexingStatus200Response implements Serializable {

    private static final long serialVersionUID = 7483725064074952373L;

    /**
     * Indexing status of the documents in the batch.
     */
    public static final String SERIALIZED_NAME_DATA = "data";
    @JsonProperty(SERIALIZED_NAME_DATA)
    @Nullable
    private List<IndexingStatus> data = new ArrayList<>();

    public GetDocumentIndexingStatus200Response addDataItem(IndexingStatus dataItem) {
        if (this.data == null) {
            this.data = new ArrayList<>();
        }
        this.data.add(dataItem);
        return this;
    }

}
