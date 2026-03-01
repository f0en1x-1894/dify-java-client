package xyz.f0en1x.tool.dify.auth;

import lombok.AllArgsConstructor;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

@AllArgsConstructor
public class AuthInterceptor implements Interceptor {

    /**
     * API密钥，用于认证请求
     */
    private final String apiKey;

    /**
     * 认证拦截器，负责在请求中添加认证信息
     */
    @NotNull
    @Override
    public Response intercept(@NotNull Chain chain) throws IOException {
        Request newRequest = chain.request()
            .newBuilder()
            .addHeader("Authorization", "Bearer " + apiKey)
            .build();
        return chain.proceed(newRequest);
    }

}
