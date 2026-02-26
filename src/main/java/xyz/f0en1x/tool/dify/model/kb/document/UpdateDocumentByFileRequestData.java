package xyz.f0en1x.tool.dify.model.kb.document;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * UpdateDocumentByFileRequestData
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UpdateDocumentByFileRequestData implements Serializable {

    private static final long serialVersionUID = 201905995342862120L;

    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    public static final String SERIALIZED_NAME_PROCESS_RULE = "process_rule";
    @JsonProperty(SERIALIZED_NAME_PROCESS_RULE)
    @Nullable
    private ProcessRule processRule;

}
