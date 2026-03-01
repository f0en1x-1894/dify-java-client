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
 * Tag
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class Tag implements Serializable {

    private static final long serialVersionUID = 5128595439517483794L;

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

    /**
     * The type of the tag.
     */
    public static final String SERIALIZED_NAME_TYPE = "type";
    @JsonProperty(SERIALIZED_NAME_TYPE)
    @Nullable
    private String type;

    /**
     * The number of datasets bound to this tag.
     */
    public static final String SERIALIZED_NAME_BINDING_COUNT = "binding_count";
    @JsonProperty(SERIALIZED_NAME_BINDING_COUNT)
    @Nullable
    private Integer bindingCount;

}
