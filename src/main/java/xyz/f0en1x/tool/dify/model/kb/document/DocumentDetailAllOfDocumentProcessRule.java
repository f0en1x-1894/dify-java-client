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
 * DocumentDetailAllOfDocumentProcessRule
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class DocumentDetailAllOfDocumentProcessRule implements Serializable {

    private static final long serialVersionUID = 7307974821125605493L;

    @Getter
    @AllArgsConstructor
    public enum ModeEnum {
        AUTOMATIC("automatic"),
        CUSTOM("custom"),
        HIERARCHICAL("hierarchical");

        @JsonValue
        private final String value;

        @JsonCreator
        public static ModeEnum fromValue(String value) {
            for (ModeEnum b : ModeEnum.values()) {
                if (b.value.equalsIgnoreCase(value)) {
                    return b;
                }
            }
            return null;
        }
    }

    /**
     * The processing mode: automatic, custom, or hierarchical.
     */
    public static final String SERIALIZED_NAME_MODE = "mode";
    @JsonProperty(SERIALIZED_NAME_MODE)
    @Nullable
    private ModeEnum mode;

    /**
     * The specific rules to apply, used when mode is custom or hierarchical.
     */
    public static final String SERIALIZED_NAME_RULES = "rules";
    @JsonProperty(SERIALIZED_NAME_RULES)
    @Nullable
    private ProcessRuleRules rules;

    /**
     * The unique identifier of the process rule.
     */
    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private String id;

    /**
     * The ID of the dataset.
     */
    public static final String SERIALIZED_NAME_DATASET_ID = "dataset_id";
    @JsonProperty(SERIALIZED_NAME_DATASET_ID)
    @Nullable
    private String datasetId;

}
