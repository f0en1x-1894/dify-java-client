package xyz.f0en1x.tool.dify.model.kb.model;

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
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RetrieveRequestRetrievalModelAllOfMetadataFilteringConditions implements Serializable {

    private static final long serialVersionUID = 2570758725567951480L;

    @Getter
    @AllArgsConstructor
    public enum LogicalOperatorEnum {
        AND("and"),
        OR("or");

        @JsonValue
        private final String value;

        @JsonCreator
        public static LogicalOperatorEnum fromValue(String value) {
            for (LogicalOperatorEnum b : LogicalOperatorEnum.values()) {
                if (b.value.equalsIgnoreCase(value)) {
                    return b;
                }
            }
            return null;
        }
    }

    /**
     * The logical operator for combining conditions.
     */
    public static final String SERIALIZED_NAME_LOGICAL_OPERATOR = "logical_operator";
    @JsonProperty(SERIALIZED_NAME_LOGICAL_OPERATOR)
    @Nullable
    private LogicalOperatorEnum logicalOperator;

    /**
     * List of conditions for filtering.
     */
    public static final String SERIALIZED_NAME_CONDITIONS = "conditions";
    @JsonProperty(SERIALIZED_NAME_CONDITIONS)
    @Nullable
    private List<RetrieveRequestRetrievalModelAllOfMetadataFilteringConditionsConditionsInner> conditions = new ArrayList<>();

    public RetrieveRequestRetrievalModelAllOfMetadataFilteringConditions addConditionsItem(
        RetrieveRequestRetrievalModelAllOfMetadataFilteringConditionsConditionsInner conditionsItem) {
        if (this.conditions == null) {
            this.conditions = new ArrayList<>();
        }
        this.conditions.add(conditionsItem);
        return this;
    }
}
