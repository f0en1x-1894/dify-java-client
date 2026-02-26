package xyz.f0en1x.tool.dify.api.chat;

import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;
import xyz.f0en1x.tool.dify.model.chat.file.FileUploadResponse;

import java.util.UUID;

public interface FilesApi {
  /**
   * File Preview
   * Preview or download uploaded files. This endpoint allows you to access files that have been previously uploaded via the File Upload API. Files can only be accessed if they belong to messages within the requesting application.
   * @param fileId The unique identifier of the file to preview, obtained from the File Upload API response. (required)
   * @param asAttachment Whether to force download the file as an attachment. Default is &#x60;false&#x60; (preview in browser). (optional, default to false)
   * @return Call&lt;ResponseBody&gt;
   */
  @GET("files/{file_id}/preview")
  Call<ResponseBody> previewChatFile(
    @Path("file_id") UUID fileId, @Query("as_attachment") Boolean asAttachment
  );

  /**
   * File Preview
   * Preview or download uploaded files. This endpoint allows you to access files that have been previously uploaded via the File Upload API. Files can only be accessed if they belong to messages within the requesting application.
   * @param fileId The unique identifier of the file to preview, obtained from the File Upload API response. (required)
   * @param asAttachment Whether to force download the file as an attachment. Default is &#x60;false&#x60; (preview in browser). (optional, default to false)
   * @return Call&lt;ResponseBody&gt;
   */
  @GET("files/{file_id}/preview")
  Call<ResponseBody> previewChatFile_0(
    @Path("file_id") UUID fileId, @Query("as_attachment") Boolean asAttachment
  );

  /**
   * File Upload
   * Upload a file (currently only images are supported) for use when sending messages, enabling multimodal understanding of images and text. Supports png, jpg, jpeg, webp, gif formats. Uploaded files are for use by the current end-user only.
   * @param _file The file to be uploaded. Supported image types: png, jpg, jpeg, webp, gif. (required)
   * @param user User identifier, defined by the developer&#39;s rules, must be unique within the application. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface. (required)
   * @return Call&lt;FileUploadResponse&gt;
   */
  @Multipart
  @POST("files/upload")
  Call<FileUploadResponse> uploadChatFile(
    @Part MultipartBody.Part _file, @Part("user") String user
  );

  /**
   * File Upload
   * Upload a file (currently only images are supported) for use when sending messages, enabling multimodal understanding of images and text. Supports png, jpg, jpeg, webp, gif formats. Uploaded files are for use by the current end-user only.
   * @param _file The file to be uploaded. Supported image types: png, jpg, jpeg, webp, gif. (required)
   * @param user User identifier, defined by the developer&#39;s rules, must be unique within the application. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface. (required)
   * @return Call&lt;FileUploadResponse&gt;
   */
  @Multipart
  @POST("files/upload")
  Call<FileUploadResponse> uploadChatFile_0(
    @Part MultipartBody.Part _file, @Part("user") String user
  );

}
