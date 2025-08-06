package com.fightStars.domain.match.dto.response;

public record StatusResponse (
	boolean isAlive,
	int currentRoomCount
){}
