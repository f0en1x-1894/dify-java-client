package xyz.f0en1x.tool.dify.api.chat;

import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import xyz.f0en1x.tool.dify.model.chat.tts.AudioToTextResponse;

import java.util.UUID;

public interface TtsApi {
  /**
   * Speech to Text
   * Convert audio file to text. Supported formats: mp3, mp4, mpeg, mpga, m4a, wav, webm. File size limit: 15MB.
   * @param _file Audio file. Supported: mp3, mp4, mpeg, mpga, m4a, wav, webm. Limit: 15MB. (required)
   * @param user User identifier. (required)
   * @return Call&lt;AudioToTextResponse&gt;
   */
  @Multipart
  @POST("audio-to-text")
  Call<AudioToTextResponse> audioToText(
    @Part MultipartBody.Part _file, @Part("user") String user
  );

  /**
   * Speech to Text
   * Convert audio file to text. Supported formats: mp3, mp4, mpeg, mpga, m4a, wav, webm. File size limit: 15MB.
   * @param _file Audio file. Supported: mp3, mp4, mpeg, mpga, m4a, wav, webm. Limit: 15MB. (required)
   * @param user User identifier. (required)
   * @return Call&lt;AudioToTextResponse&gt;
   */
  @Multipart
  @POST("audio-to-text")
  Call<AudioToTextResponse> audioToText_0(
    @Part MultipartBody.Part _file, @Part("user") String user
  );

  /**
   * Text to Audio
   * Convert text to speech.
   * @param user User identifier. (required)
   * @param messageId Message ID (priority if both text and message_id provided). (optional)
   * @param text Speech content. (optional)
   * @return Call&lt;ResponseBody&gt;
   */
  @Multipart
  @POST("text-to-audio")
  Call<ResponseBody> textToAudioChat(
    @Part("user") String user, @Part("message_id") UUID messageId, @Part("text") String text
  );

  /**
   * Text to Audio
   * Convert text to speech.
   * @param user User identifier. (required)
   * @param messageId Message ID (priority if both text and message_id provided). (optional)
   * @param text Speech content. (optional)
   * @return Call&lt;ResponseBody&gt;
   */
  @Multipart
  @POST("text-to-audio")
  Call<ResponseBody> textToAudioChat_0(
    @Part("user") String user, @Part("message_id") UUID messageId, @Part("text") String text
  );

}
