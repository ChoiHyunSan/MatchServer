package com.fightStars.domain.match.exception;

import org.springframework.http.HttpStatus;

import com.fightStars.global.exception.ErrorCode;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum RoomErrorCode implements ErrorCode {
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "ROOM_001", "올바르지 않은 요청 값입니다"),
    SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "ROOM_002", "매칭을 할 수 없습니다.");

    private final HttpStatus status;
    private final String code;
    private final String message;
}
