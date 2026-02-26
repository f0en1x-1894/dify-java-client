package xyz.f0en1x.tool.dify.model.kb.document;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * UpdateDocumentByTextRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UpdateDocumentByTextRequest implements Serializable {

    private static final long serialVersionUID = 5858180389427889325L;

    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    public static final String SERIALIZED_NAME_TEXT = "text";
    @JsonProperty(SERIALIZED_NAME_TEXT)
    @Nullable
    private String text;

    public static final String SERIALIZED_NAME_PROCESS_RULE = "process_rule";
    @JsonProperty(SERIALIZED_NAME_PROCESS_RULE)
    @Nullable
    private ProcessRule processRule;

}
