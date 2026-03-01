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
 * UpdateKnowledgeTagRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UpdateKnowledgeTagRequest implements Serializable {

    private static final long serialVersionUID = 6085683830905568355L;

    /**
     * The ID of the tag to modify.
     */
    public static final String SERIALIZED_NAME_TAG_ID = "tag_id";
    @JsonProperty(SERIALIZED_NAME_TAG_ID)
    @Nonnull
    private UUID tagId;

    /**
     * The new name for the tag.
     */
    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nonnull
    private String name;

}
