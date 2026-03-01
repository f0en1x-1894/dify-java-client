package xyz.f0en1x.tool.dify.model.kb.chunk;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * ChildChunkResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChildChunkResponse implements Serializable {

    private static final long serialVersionUID = -2355116895547845511L;

    /**
     * The created child chunk.
     */
    public static final String SERIALIZED_NAME_DATA = "data";
    @JsonProperty(SERIALIZED_NAME_DATA)
    @Nullable
    private ChildChunk data;

}
