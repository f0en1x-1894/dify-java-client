package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.DoubleNode;
import com.fasterxml.jackson.databind.node.IntNode;
import com.fasterxml.jackson.databind.node.LongNode;
import com.fasterxml.jackson.databind.node.TextNode;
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

    /**
     * Name of the metadata field.
     */
    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    /**
     * The operator for comparison.
     */
    public static final String SERIALIZED_NAME_COMPARISON_OPERATOR = "comparison_operator";
    @JsonProperty(SERIALIZED_NAME_COMPARISON_OPERATOR)
    @Nullable
    private String comparisonOperator;

    /**
     * The value to compare against.
     */
    public static final String SERIALIZED_NAME_VALUE = "value";
    @JsonProperty(SERIALIZED_NAME_VALUE)
    @Nullable
    private JsonNode value;

    public static class RetrieveRequestRetrievalModelAllOfMetadataFilteringConditionsConditionsInnerBuilder {

        public RetrieveRequestRetrievalModelAllOfMetadataFilteringConditionsConditionsInnerBuilder value(String value) {
            this.value = new TextNode(value);
            return this;
        }

        public RetrieveRequestRetrievalModelAllOfMetadataFilteringConditionsConditionsInnerBuilder value(Integer value) {
            this.value = new IntNode(value);
            return this;
        }

        public RetrieveRequestRetrievalModelAllOfMetadataFilteringConditionsConditionsInnerBuilder value(Long value) {
            this.value = new LongNode(value);
            return this;
        }

        public RetrieveRequestRetrievalModelAllOfMetadataFilteringConditionsConditionsInnerBuilder value(Double value) {
            this.value = new DoubleNode(value);
            return this;
        }

    }
}
