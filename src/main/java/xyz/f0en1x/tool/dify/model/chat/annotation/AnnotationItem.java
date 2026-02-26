package xyz.f0en1x.tool.dify.model.chat.annotation;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * AnnotationItem
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class AnnotationItem implements Serializable {

    private static final long serialVersionUID = 3906674056411761640L;

    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private String id;

    public static final String SERIALIZED_NAME_QUESTION = "question";
    @JsonProperty(SERIALIZED_NAME_QUESTION)
    @Nullable
    private String question;

    public static final String SERIALIZED_NAME_ANSWER = "answer";
    @JsonProperty(SERIALIZED_NAME_ANSWER)
    @Nullable
    private String answer;

    public static final String SERIALIZED_NAME_HIT_COUNT = "hit_count";
    @JsonProperty(SERIALIZED_NAME_HIT_COUNT)
    @Nullable
    private Integer hitCount;

    public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
    @JsonProperty(SERIALIZED_NAME_CREATED_AT)
    @Nullable
    private Long createdAt;
}

