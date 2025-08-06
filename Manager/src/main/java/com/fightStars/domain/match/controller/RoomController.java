package com.fightStars.domain.match.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.fightStars.domain.match.dto.request.RoomCreateRequest;
import com.fightStars.domain.match.dto.response.RoomCreateResponse;
import com.fightStars.domain.match.service.RoomService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/v1/rooms")
@AllArgsConstructor
public class RoomController {

	private final RoomService roomService;

	@PostMapping
	@PreAuthorize("hasRole('Server')")
	@ResponseStatus(HttpStatus.OK)
	public RoomCreateResponse createRoom(
		@RequestBody RoomCreateRequest request
	){
		log.debug("Call Create Room API");

		return roomService.dispatchRoomCreate(request);
	}
}
