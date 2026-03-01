package xyz.f0en1x.tool.dify.model.kb.meta;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.UUID;

/**
 * QueryDatasetTags200ResponseDataInner
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class QueryDatasetTags200ResponseDataInner implements Serializable {

    private static final long serialVersionUID = -5787815742984481637L;

    /**
     * The unique identifier of the tag.
     */
    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    /**
     * The name of the tag.
     */
    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

}
