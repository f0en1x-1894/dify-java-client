package xyz.f0en1x.tool.dify.model.kb.meta;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * CreateKnowledgeTagRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class CreateKnowledgeTagRequest implements Serializable {

    private static final long serialVersionUID = -2343104132253167556L;

    /**
     * The name of the new tag.
     */
    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nonnull
    private String name;

}
