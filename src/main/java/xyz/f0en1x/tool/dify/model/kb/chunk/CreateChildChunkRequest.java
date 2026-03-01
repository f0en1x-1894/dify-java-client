package xyz.f0en1x.tool.dify.model.kb.chunk;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * CreateChildChunkRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class CreateChildChunkRequest implements Serializable {

    private static final long serialVersionUID = 2211358042021791087L;

    /**
     * The content of the child chunk.
     */
    public static final String SERIALIZED_NAME_CONTENT = "content";
    @JsonProperty(SERIALIZED_NAME_CONTENT)
    @Nonnull
    private String content;

}
