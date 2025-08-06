package com.fightStars.domain.match.dto.request;

import java.util.List;

import com.fightStars.domain.match.dto.UserGameInfo;

public record RoomCreateRequest (
	String mode,
	List<UserGameInfo> userInfos
){}
