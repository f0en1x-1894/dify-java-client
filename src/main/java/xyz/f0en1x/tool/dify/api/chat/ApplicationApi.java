package xyz.f0en1x.tool.dify.api.chat;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import xyz.f0en1x.tool.dify.model.chat.application.AppInfoResponse;
import xyz.f0en1x.tool.dify.model.chat.application.AppMetaResponse;
import xyz.f0en1x.tool.dify.model.chat.application.ChatAppParametersResponse;
import xyz.f0en1x.tool.dify.model.chat.application.WebAppSettingsResponse;

public interface ApplicationApi {
  /**
   * Get Application Basic Information
   * Used to get basic information about this application.
   * @return Call&lt;AppInfoResponse&gt;
   */
  @GET("info")
  Call<AppInfoResponse> getChatAppInfo();
    

  /**
   * Get Application Basic Information
   * Used to get basic information about this application.
   * @return Call&lt;AppInfoResponse&gt;
   */
  @GET("info")
  Call<AppInfoResponse> getChatAppInfo_0();
    

  /**
   * Get Application Meta Information
   * Used to get icons of tools in this application.
   * @return Call&lt;AppMetaResponse&gt;
   */
  @GET("meta")
  Call<AppMetaResponse> getChatAppMeta();
    

  /**
   * Get Application Meta Information
   * Used to get icons of tools in this application.
   * @return Call&lt;AppMetaResponse&gt;
   */
  @GET("meta")
  Call<AppMetaResponse> getChatAppMeta_0();
    

  /**
   * Get Application Parameters Information
   * Used at the start of entering the page to obtain information such as features, input parameter names, types, and default values.
   * @param user User identifier, defined by the developer&#39;s rules, must be unique within the application. (required)
   * @return Call&lt;ChatAppParametersResponse&gt;
   */
  @GET("parameters")
  Call<ChatAppParametersResponse> getChatAppParameters(
    @Query("user") String user
  );

  /**
   * Get Application Parameters Information
   * Used at the start of entering the page to obtain information such as features, input parameter names, types, and default values.
   * @param user User identifier, defined by the developer&#39;s rules, must be unique within the application. (required)
   * @return Call&lt;ChatAppParametersResponse&gt;
   */
  @GET("parameters")
  Call<ChatAppParametersResponse> getChatAppParameters_0(
    @Query("user") String user
  );

  /**
   * Get Application WebApp Settings
   * Used to get the WebApp settings of the application.
   * @return Call&lt;WebAppSettingsResponse&gt;
   */
  @GET("site")
  Call<WebAppSettingsResponse> getChatWebAppSettings();
    

  /**
   * Get Application WebApp Settings
   * Used to get the WebApp settings of the application.
   * @return Call&lt;WebAppSettingsResponse&gt;
   */
  @GET("site")
  Call<WebAppSettingsResponse> getChatWebAppSettings_0();
    

}
