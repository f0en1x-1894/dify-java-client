package xyz.f0en1x.tool.dify.model.kb.dataset;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * UpdateDatasetRequestPartialMemberListInner
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UpdateDatasetRequestPartialMemberListInner implements Serializable {

    private static final long serialVersionUID = 1204205053297042563L;

    /**
     * User ID of the member.
     */
    public static final String SERIALIZED_NAME_USER_ID = "user_id";
    @JsonProperty(SERIALIZED_NAME_USER_ID)
    @Nonnull
    private String userId;

}
