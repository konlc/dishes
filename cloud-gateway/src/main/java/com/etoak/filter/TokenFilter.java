package com.etoak.filter;

import cn.hutool.json.JSONUtil;
import com.etoak.common.core.vo.ResultVO;
import com.etoak.common.jwt.JwtUtil;
import com.etoak.properties.WhiteListProperties;
import io.jsonwebtoken.ExpiredJwtException;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Service
// 最高优先级
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TokenFilter implements GlobalFilter {

    public static final Logger log = LoggerFactory.getLogger(TokenFilter.class);

    @Autowired
    WhiteListProperties whiteListProperties;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        ServerHttpResponse response = exchange.getResponse();
        String uri = request.getPath().value();
        log.info("请求地址{}", uri);
        if (whiteListProperties.getUris().contains(uri)) {
            return chain.filter(exchange);
        }

        String token = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (StringUtils.isEmpty(token)) {
            return noAuth("请传入令牌!", response);
        }

        try {
            JwtUtil.parse(token);
        } catch (ExpiredJwtException e) {
            return noAuth("令牌过期了,请重新登录!",response);
        } catch (Exception e) {
            return noAuth("令牌错误,请重新登录!",response);
        }


        return chain.filter(exchange);
    }

    public Mono<Void> noAuth(String message, ServerHttpResponse response) {
        response.getHeaders().set(HttpHeaders.CONTENT_TYPE, "application/json;charset=utf-8");

        ResultVO<Object> resultVO = ResultVO.failed(ResultVO.FORBIDDEN_CODE, message);
        String jsonStr = JSONUtil.toJsonStr(resultVO);
        DataBuffer dataBuffer = response.bufferFactory().wrap(jsonStr.getBytes());
        return response.writeWith(Mono.just(dataBuffer));
    }
}
