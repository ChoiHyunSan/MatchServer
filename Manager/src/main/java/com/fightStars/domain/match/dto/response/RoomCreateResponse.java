package com.fightStars.domain.match.dto.response;

import lombok.Builder;

@Builder
public record RoomCreateResponse(
	String roomId,
	String password,
	String ip,
	int port
) {
}
