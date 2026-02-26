package xyz.f0en1x.tool.dify.model.chat.annotation;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * InitialAnnotationReplySettingsStatusResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class InitialAnnotationReplySettingsStatusResponse implements Serializable {

  private static final long serialVersionUID = -2338082630109010395L;

  public static final String SERIALIZED_NAME_JOB_ID = "job_id";
  @JsonProperty(SERIALIZED_NAME_JOB_ID)
  @Nullable
  private String jobId;

  public static final String SERIALIZED_NAME_JOB_STATUS = "job_status";
  @JsonProperty(SERIALIZED_NAME_JOB_STATUS)
  @Nullable
  private String jobStatus;

  public static final String SERIALIZED_NAME_ERROR_MSG = "error_msg";
  @JsonProperty(SERIALIZED_NAME_ERROR_MSG)
  @Nullable
  private String errorMsg;

}

