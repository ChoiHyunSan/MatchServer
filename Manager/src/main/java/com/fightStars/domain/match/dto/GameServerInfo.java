package com.fightStars.domain.match.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GameServerInfo {
	private String name;
	private String baseUrl;
	private int currentRoomCount;
	private boolean isAlive = true;
}
