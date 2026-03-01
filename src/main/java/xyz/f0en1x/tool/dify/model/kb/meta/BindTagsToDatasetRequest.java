package xyz.f0en1x.tool.dify.model.kb.meta;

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
 * BindTagsToDatasetRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class BindTagsToDatasetRequest implements Serializable {

    private static final long serialVersionUID = -4336323233706284765L;

    /**
     * The ID of the dataset to bind tags to.
     */
    public static final String SERIALIZED_NAME_TARGET_ID = "target_id";
    @JsonProperty(SERIALIZED_NAME_TARGET_ID)
    @Nonnull
    private UUID targetId;

    /**
     * A list of tag IDs to bind.
     */
    public static final String SERIALIZED_NAME_TAG_IDS = "tag_ids";
    @JsonProperty(SERIALIZED_NAME_TAG_IDS)
    @Nonnull
    private List<UUID> tagIds = new ArrayList<>();

    public BindTagsToDatasetRequest addTagIdsItem(UUID tagIdsItem) {
        if (this.tagIds == null) {
            this.tagIds = new ArrayList<>();
        }
        this.tagIds.add(tagIdsItem);
        return this;
    }

}
