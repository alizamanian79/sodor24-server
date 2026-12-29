package com.app.server.util.signature_service_producer.dto;

public record RpcResponse<T>(boolean success, T data, String errorType, String message) {

    public static <T> RpcResponse<T> ok(T data) {
        return new RpcResponse<>(true, data, null, null);
    }

    public static <T> RpcResponse<T> fail(Throwable e) {
        return new RpcResponse<>(false, null, e.getClass().getSimpleName(), e.getMessage());
    }
}