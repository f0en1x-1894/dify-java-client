package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * ChatAppParametersResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChatAppParametersResponse implements Serializable {

  private static final long serialVersionUID = 2679848825142762524L;

  public static final String SERIALIZED_NAME_OPENING_STATEMENT = "opening_statement";
  @JsonProperty(SERIALIZED_NAME_OPENING_STATEMENT)
  @Nullable
  private String openingStatement;

  public static final String SERIALIZED_NAME_SUGGESTED_QUESTIONS = "suggested_questions";
  @JsonProperty(SERIALIZED_NAME_SUGGESTED_QUESTIONS)
  @Nullable
  private List<String> suggestedQuestions = new ArrayList<>();

  public static final String SERIALIZED_NAME_SUGGESTED_QUESTIONS_AFTER_ANSWER = "suggested_questions_after_answer";
  @JsonProperty(SERIALIZED_NAME_SUGGESTED_QUESTIONS_AFTER_ANSWER)
  @Nullable
  private ChatAppParametersResponseSuggestedQuestionsAfterAnswer suggestedQuestionsAfterAnswer;

  public static final String SERIALIZED_NAME_SPEECH_TO_TEXT = "speech_to_text";
  @JsonProperty(SERIALIZED_NAME_SPEECH_TO_TEXT)
  @Nullable
  private ChatAppParametersResponseSuggestedQuestionsAfterAnswer speechToText;

  public static final String SERIALIZED_NAME_TEXT_TO_SPEECH = "text_to_speech";
  @JsonProperty(SERIALIZED_NAME_TEXT_TO_SPEECH)
  @Nullable
  private ChatAppParametersResponseTextToSpeech textToSpeech;

  public static final String SERIALIZED_NAME_RETRIEVER_RESOURCE = "retriever_resource";
  @JsonProperty(SERIALIZED_NAME_RETRIEVER_RESOURCE)
  @Nullable
  private ChatAppParametersResponseSuggestedQuestionsAfterAnswer retrieverResource;

  public static final String SERIALIZED_NAME_ANNOTATION_REPLY = "annotation_reply";
  @JsonProperty(SERIALIZED_NAME_ANNOTATION_REPLY)
  @Nullable
  private ChatAppParametersResponseSuggestedQuestionsAfterAnswer annotationReply;

  public static final String SERIALIZED_NAME_USER_INPUT_FORM = "user_input_form";
  @JsonProperty(SERIALIZED_NAME_USER_INPUT_FORM)
  @Nullable
  private List<UserInputFormItem> userInputForm = new ArrayList<>();

  public static final String SERIALIZED_NAME_FILE_UPLOAD = "file_upload";
  @JsonProperty(SERIALIZED_NAME_FILE_UPLOAD)
  @Nullable
  private ChatAppParametersResponseFileUpload fileUpload;

  public static final String SERIALIZED_NAME_SYSTEM_PARAMETERS = "system_parameters";
  @JsonProperty(SERIALIZED_NAME_SYSTEM_PARAMETERS)
  @Nullable
  private ChatAppParametersResponseSystemParameters systemParameters;

  public ChatAppParametersResponse addSuggestedQuestionsItem(String suggestedQuestionsItem) {
    if (this.suggestedQuestions == null) {
      this.suggestedQuestions = new ArrayList<>();
    }
    this.suggestedQuestions.add(suggestedQuestionsItem);
    return this;
  }

  public ChatAppParametersResponse addUserInputFormItem(UserInputFormItem userInputFormItem) {
    if (this.userInputForm == null) {
      this.userInputForm = new ArrayList<>();
    }
    this.userInputForm.add(userInputFormItem);
    return this;
  }

}

