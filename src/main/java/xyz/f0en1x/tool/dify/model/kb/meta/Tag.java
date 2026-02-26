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

    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    public static final String SERIALIZED_NAME_TYPE = "type";
    @JsonProperty(SERIALIZED_NAME_TYPE)
    @Nullable
    private String type;

    public static final String SERIALIZED_NAME_BINDING_COUNT = "binding_count";
    @JsonProperty(SERIALIZED_NAME_BINDING_COUNT)
    @Nullable
    private Integer bindingCount;

}
