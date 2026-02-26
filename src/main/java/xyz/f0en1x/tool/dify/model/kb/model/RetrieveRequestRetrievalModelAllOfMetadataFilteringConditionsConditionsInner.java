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
public class RetrieveRequestRetrievalModelAllOfMetadataFilteringConditionsConditionsInner implements Serializable {

    private static final long serialVersionUID = -3736801979528134743L;

    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    public static final String SERIALIZED_NAME_COMPARISON_OPERATOR = "comparison_operator";
    @JsonProperty(SERIALIZED_NAME_COMPARISON_OPERATOR)
    @Nullable
    private String comparisonOperator;

    public static final String SERIALIZED_NAME_VALUE = "value";
    @JsonProperty(SERIALIZED_NAME_VALUE)
    @Nullable
    private RetrieveRequestRetrievalModelAllOfMetadataFilteringConditionsConditionsInnerValue value;
}
