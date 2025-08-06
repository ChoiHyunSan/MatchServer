package com.fightStars.domain.match.implement;

import org.springframework.stereotype.Component;

import com.fightStars.domain.match.dto.request.RoomCreateRequest;
import com.fightStars.domain.match.exception.RoomErrorCode;
import com.fightStars.global.exception.BusinessException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class RoomCreateValidator {

	public void validate(RoomCreateRequest request){
		if(request == null || request.mode() == null || request.mode().isEmpty() || request.userInfos().isEmpty()) {
			throw new BusinessException(RoomErrorCode.INVALID_REQUEST);
		}
	}
}
