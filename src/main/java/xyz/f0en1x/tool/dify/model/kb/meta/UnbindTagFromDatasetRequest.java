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
 * UnbindTagFromDatasetRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UnbindTagFromDatasetRequest implements Serializable {

    private static final long serialVersionUID = -8607973825267635947L;

    /**
     * The ID of the dataset.
     */
    public static final String SERIALIZED_NAME_TARGET_ID = "target_id";
    @JsonProperty(SERIALIZED_NAME_TARGET_ID)
    @Nonnull
    private UUID targetId;

    /**
     * The ID of the tag to unbind.
     */
    public static final String SERIALIZED_NAME_TAG_ID = "tag_id";
    @JsonProperty(SERIALIZED_NAME_TAG_ID)
    @Nonnull
    private UUID tagId;

}
