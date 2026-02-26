package xyz.f0en1x.tool.dify.api.chat;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;
import xyz.f0en1x.tool.dify.model.chat.annotation.AnnotationItem;
import xyz.f0en1x.tool.dify.model.chat.annotation.AnnotationListResponse;
import xyz.f0en1x.tool.dify.model.chat.annotation.CreateAnnotationRequest;
import xyz.f0en1x.tool.dify.model.chat.annotation.InitialAnnotationReplySettingsRequest;
import xyz.f0en1x.tool.dify.model.chat.annotation.InitialAnnotationReplySettingsResponse;
import xyz.f0en1x.tool.dify.model.chat.annotation.InitialAnnotationReplySettingsStatusResponse;
import xyz.f0en1x.tool.dify.model.chat.annotation.UpdateAnnotationRequest;

public interface AnnotationsApi {
  /**
   * Create Annotation
   * Creates a new annotation.
   * @param createAnnotationRequest  (optional)
   * @return Call&lt;AnnotationItem&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("apps/annotations")
  Call<AnnotationItem> createAnnotation(
    @Body CreateAnnotationRequest createAnnotationRequest
  );

  /**
   * Create Annotation
   * Creates a new annotation.
   * @param createAnnotationRequest  (optional)
   * @return Call&lt;AnnotationItem&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("apps/annotations")
  Call<AnnotationItem> createAnnotation_0(
    @Body CreateAnnotationRequest createAnnotationRequest
  );

  /**
   * Delete Annotation
   * Deletes an annotation.
   * @param annotationId Annotation ID. (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("apps/annotations/{annotation_id}")
  Call<Void> deleteAnnotation(
    @Path("annotation_id") String annotationId
  );

  /**
   * Delete Annotation
   * Deletes an annotation.
   * @param annotationId Annotation ID. (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("apps/annotations/{annotation_id}")
  Call<Void> deleteAnnotation_0(
    @Path("annotation_id") String annotationId
  );

  /**
   * Get Annotation List
   * Retrieves a list of annotations for the application.
   * @param page Page number. (optional, default to 1)
   * @param limit Number of items returned, default 20, range 1-100. (optional, default to 20)
   * @return Call&lt;AnnotationListResponse&gt;
   */
  @GET("apps/annotations")
  Call<AnnotationListResponse> getAnnotationList(
    @Query("page") Integer page, @Query("limit") Integer limit
  );

  /**
   * Get Annotation List
   * Retrieves a list of annotations for the application.
   * @param page Page number. (optional, default to 1)
   * @param limit Number of items returned, default 20, range 1-100. (optional, default to 20)
   * @return Call&lt;AnnotationListResponse&gt;
   */
  @GET("apps/annotations")
  Call<AnnotationListResponse> getAnnotationList_0(
    @Query("page") Integer page, @Query("limit") Integer limit
  );

  /**
   * Query Initial Annotation Reply Settings Task Status
   * Queries the status of an asynchronously executed annotation reply settings task.
   * @param action Action, must be the same as in the initial settings call (&#39;enable&#39; or &#39;disable&#39;). (required)
   * @param jobId Job ID obtained from the initial settings call. (required)
   * @return Call&lt;InitialAnnotationReplySettingsStatusResponse&gt;
   */
  @GET("apps/annotation-reply/{action}/status/{job_id}")
  Call<InitialAnnotationReplySettingsStatusResponse> getInitialAnnotationReplySettingsStatus(
    @Path("action") String action, @Path("job_id") String jobId
  );

  /**
   * Query Initial Annotation Reply Settings Task Status
   * Queries the status of an asynchronously executed annotation reply settings task.
   * @param action Action, must be the same as in the initial settings call (&#39;enable&#39; or &#39;disable&#39;). (required)
   * @param jobId Job ID obtained from the initial settings call. (required)
   * @return Call&lt;InitialAnnotationReplySettingsStatusResponse&gt;
   */
  @GET("apps/annotation-reply/{action}/status/{job_id}")
  Call<InitialAnnotationReplySettingsStatusResponse> getInitialAnnotationReplySettingsStatus_0(
    @Path("action") String action, @Path("job_id") String jobId
  );

  /**
   * Initial Annotation Reply Settings
   * Enable or disable annotation reply settings and configure embedding models. This interface is executed asynchronously.
   * @param action Action, can only be &#39;enable&#39; or &#39;disable&#39;. (required)
   * @param initialAnnotationReplySettingsRequest  (optional)
   * @return Call&lt;InitialAnnotationReplySettingsResponse&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("apps/annotation-reply/{action}")
  Call<InitialAnnotationReplySettingsResponse> initialAnnotationReplySettings(
    @Path("action") String action, @Body InitialAnnotationReplySettingsRequest initialAnnotationReplySettingsRequest
  );

  /**
   * Initial Annotation Reply Settings
   * Enable or disable annotation reply settings and configure embedding models. This interface is executed asynchronously.
   * @param action Action, can only be &#39;enable&#39; or &#39;disable&#39;. (required)
   * @param initialAnnotationReplySettingsRequest  (optional)
   * @return Call&lt;InitialAnnotationReplySettingsResponse&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("apps/annotation-reply/{action}")
  Call<InitialAnnotationReplySettingsResponse> initialAnnotationReplySettings_0(
    @Path("action") String action, @Body InitialAnnotationReplySettingsRequest initialAnnotationReplySettingsRequest
  );

  /**
   * Update Annotation
   * Updates an existing annotation.
   * @param annotationId Annotation ID. (required)
   * @param updateAnnotationRequest  (optional)
   * @return Call&lt;AnnotationItem&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @PUT("apps/annotations/{annotation_id}")
  Call<AnnotationItem> updateAnnotation(
    @Path("annotation_id") String annotationId, @Body UpdateAnnotationRequest updateAnnotationRequest
  );

  /**
   * Update Annotation
   * Updates an existing annotation.
   * @param annotationId Annotation ID. (required)
   * @param updateAnnotationRequest  (optional)
   * @return Call&lt;AnnotationItem&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @PUT("apps/annotations/{annotation_id}")
  Call<AnnotationItem> updateAnnotation_0(
    @Path("annotation_id") String annotationId, @Body UpdateAnnotationRequest updateAnnotationRequest
  );

}
