package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RetrieveResponseQuery implements Serializable {

    private static final long serialVersionUID = 4743614586882757891L;

    /**
     * The content of the query.
     */
    public static final String SERIALIZED_NAME_CONTENT = "content";
    @JsonProperty(SERIALIZED_NAME_CONTENT)
    @Nullable
    private String content;

}
