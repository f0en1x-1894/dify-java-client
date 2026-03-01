package xyz.f0en1x.tool.dify.model.kb.document;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * BatchUpdateDocumentStatusRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class BatchUpdateDocumentStatusRequest implements Serializable {

    private static final long serialVersionUID = -2271332726316348408L;

    /**
     * A list of document IDs to perform the action on.
     */
    public static final String SERIALIZED_NAME_DOCUMENT_IDS = "document_ids";
    @JsonProperty(SERIALIZED_NAME_DOCUMENT_IDS)
    @Nonnull
    private List<UUID> documentIds = new ArrayList<>();

    public BatchUpdateDocumentStatusRequest addDocumentIdsItem(UUID documentIdsItem) {
        if (this.documentIds == null) {
            this.documentIds = new ArrayList<>();
        }
        this.documentIds.add(documentIdsItem);
        return this;
    }

}
