package xyz.f0en1x.tool.dify.model.kb.meta;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;
import java.util.UUID;

/**
 * DeleteKnowledgeTagRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class DeleteKnowledgeTagRequest implements Serializable {

    private static final long serialVersionUID = 6791676146819720494L;

    /**
     * The ID of the tag to delete.
     */
    public static final String SERIALIZED_NAME_TAG_ID = "tag_id";
    @JsonProperty(SERIALIZED_NAME_TAG_ID)
    @Nonnull
    private UUID tagId;

}
