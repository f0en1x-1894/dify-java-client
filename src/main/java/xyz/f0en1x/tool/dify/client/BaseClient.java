package xyz.f0en1x.tool.dify.client;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Converter;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;
import xyz.f0en1x.tool.dify.auth.AuthInterceptor;
import xyz.f0en1x.tool.dify.config.DifyApiProperties;
import xyz.f0en1x.tool.dify.exception.DifyApiException;
import xyz.f0en1x.tool.dify.model.ErrorResponse;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Dify API客户端基类
 * 包含公共功能和属性
 */
@Slf4j
public abstract class BaseClient {

    private static final AtomicBoolean initialized = new AtomicBoolean(false);

    protected static final ObjectMapper objectMapper = new ObjectMapper()
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        .configure(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES, false)
        .configure(DeserializationFeature.FAIL_ON_UNRESOLVED_OBJECT_IDS, false)
        .configure(DeserializationFeature.FAIL_ON_INVALID_SUBTYPE, false)
        .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);

    /**
     * 共享的HTTP客户端实例，所有服务实例共用，避免重复创建
     */
    private static OkHttpClient sharedClient;

    private static final Converter.Factory converterFactory = JacksonConverterFactory.create(objectMapper);

    /**
     * 创建共享的HTTP客户端实例，包含基本配置和认证拦截器
     *
     * @param apiProperties API配置属性
     */
    public static OkHttpClient createSharedClient(DifyApiProperties apiProperties) {
        OkHttpClient.Builder clientBuilder = new OkHttpClient.Builder()
            .callTimeout(apiProperties.getCallTimeoutSeconds(), java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(apiProperties.getReadTimeoutSeconds(), java.util.concurrent.TimeUnit.SECONDS)
            .pingInterval(apiProperties.getPingIntervalSeconds(), java.util.concurrent.TimeUnit.SECONDS);
        if (apiProperties.isEnableLogging()) {
            clientBuilder.addInterceptor(new okhttp3.logging.HttpLoggingInterceptor()
                .setLevel(okhttp3.logging.HttpLoggingInterceptor.Level.BODY));
        }
        clientBuilder.addInterceptor(new AuthInterceptor(apiProperties.getApiKey()));
        return clientBuilder.build();
    }

    protected static void initSharedClient(DifyApiProperties apiProperties) {
        if (initialized.compareAndSet(false, true)) {
            sharedClient = createSharedClient(apiProperties);
        }
    }

    /**
     * 创建服务实例
     *
     * @param serviceClass 服务接口类
     * @param apiProperties API配置属性
     * @return 服务实例
     * @param <T> 服务类型
     */
    protected <T> T createService(Class<T> serviceClass, DifyApiProperties apiProperties) {
        if (apiProperties == null) {
            throw new IllegalArgumentException("API properties cannot be null");
        }
        initSharedClient(apiProperties);
        return createService(serviceClass, apiProperties.getBaseUrl(), sharedClient);
    }

    /**
     * 创建服务实例，允许指定HTTP客户端
     *
     * @param serviceClass 服务接口类
     * @param baseUrl API基础URL
     * @param httpClient HTTP客户端实例
     * @return 服务实例
     * @param <T> 服务类型
     */
    protected <T> T createService(Class<T> serviceClass, String baseUrl, OkHttpClient httpClient) {
        if (!baseUrl.endsWith("/")) {
            baseUrl += "/";
        }

        Retrofit.Builder retrofitBuilder = new Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(converterFactory)
            .client(httpClient);
        Retrofit retrofit = retrofitBuilder.build();

        return retrofit.create(serviceClass);
    }

    protected <T> T executeSync(Call<T> call) {
        try {
            Response<T> response = call.execute();
            if (response.isSuccessful()) {
                return response.body();
            } else {
                ErrorResponse errorResponse = null;
                ResponseBody errorBody = response.errorBody();
                if (errorBody != null) {
                    try (ResponseBody body = errorBody) {
                        errorResponse = objectMapper.readValue(body.string(), ErrorResponse.class);
                    } catch (Exception e) {
                        log.warn("Failed to parse error response: {}", e.getMessage(), e);
                    }
                }
                if (errorResponse != null) {
                    throw new DifyApiException(errorResponse);
                } else {
                    throw new DifyApiException(response.code(), "api_error",
                        "API request failed with status code: " + response.code());
                }
            }
        } catch (IOException e) {
            log.error("IO exception during API call: {}", e.getMessage(), e);
            throw new DifyApiException(500, "io_exception", "IO异常: " + e.getMessage());
        }
    }

}
