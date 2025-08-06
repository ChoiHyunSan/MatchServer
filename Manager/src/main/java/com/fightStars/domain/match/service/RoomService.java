package com.fightStars.domain.match.service;

import org.springframework.stereotype.Service;

import com.fightStars.domain.match.dto.request.RoomCreateRequest;
import com.fightStars.domain.match.dto.response.RoomCreateResponse;
import com.fightStars.domain.match.implement.GameServerSelector;
import com.fightStars.domain.match.implement.RoomCreateValidator;
import com.fightStars.domain.match.implement.RoomWebClient;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class RoomService {

	private final GameServerSelector gameServerSelector;
	private final RoomCreateValidator roomCreateValidator;
	private final RoomWebClient roomWebClient;

	public RoomCreateResponse dispatchRoomCreate(RoomCreateRequest request) {
		
		// Request 검증
		roomCreateValidator.validate(request);
		
		// Request를 전달
		return roomWebClient.createRoomRequest(gameServerSelector.pick(), request);
	}
}
