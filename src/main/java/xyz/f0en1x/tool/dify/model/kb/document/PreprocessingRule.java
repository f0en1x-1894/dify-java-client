package xyz.f0en1x.tool.dify.model.kb.document;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * A rule for preprocessing document content.
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class PreprocessingRule implements Serializable {

    private static final long serialVersionUID = -6675776126015264376L;

    @Getter
    @AllArgsConstructor
    public enum IdEnum {
        REMOVE_EXTRA_SPACES("remove_extra_spaces"),
        REMOVE_URLS_EMAILS("remove_urls_emails");

        @JsonValue
        private final String value;

        @JsonCreator
        public static IdEnum fromValue(String value) {
            for (IdEnum b : IdEnum.values()) {
                if (b.value.equalsIgnoreCase(value)) {
                    return b;
                }
            }
            return null;
        }
    }

    /**
     * The unique identifier for the preprocessing rule.
     */
    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private IdEnum id;

    /**
     * Whether this rule is enabled.
     */
    public static final String SERIALIZED_NAME_ENABLED = "enabled";
    @JsonProperty(SERIALIZED_NAME_ENABLED)
    @Nullable
    private Boolean enabled;

}
