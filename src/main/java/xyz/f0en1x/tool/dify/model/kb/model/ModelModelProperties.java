package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * ModelModelProperties
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ModelModelProperties implements Serializable {

    private static final long serialVersionUID = 3952420312545748772L;

    public static final String SERIALIZED_NAME_CONTEXT_SIZE = "context_size";
    @JsonProperty(SERIALIZED_NAME_CONTEXT_SIZE)
    @Nullable
    private Integer contextSize;
}
