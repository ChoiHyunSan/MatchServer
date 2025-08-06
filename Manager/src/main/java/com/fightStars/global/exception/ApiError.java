package com.fightStars.global.exception;

public record ApiError(
        String code,
        String message
) {
    public static ApiError of(ErrorCode ec){
        return new ApiError(ec.getCode(), ec.getMessage());
    }
}
