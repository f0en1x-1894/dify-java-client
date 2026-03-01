package xyz.f0en1x.tool.dify.config;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * Dify API属性类
 * 用于加载和存储Dify API相关的配置属性
 *
 * @author f0en1x
 */
@Getter
@Setter
@Accessors(chain = true)
public class DifyApiProperties implements Serializable {

    private static final long serialVersionUID = -6867438171173771482L;

    /**
     * Dify API的基础URL
     */
    private String baseUrl;

    /**
     * Dify API的访问密钥
     */
    private String apiKey;

    /**
     * API调用的超时时间，单位为秒
     */
    private int callTimeoutSeconds = 120;

    /**
     * API读取响应的超时时间，单位为秒
     */
    private int readTimeoutSeconds = 120;

    /**
     * API连接的ping间隔时间，单位为秒
     */
    private int pingIntervalSeconds = 20;

    /**
    * 是否启用日志记录
    */
    private boolean enableLogging = false;

}
