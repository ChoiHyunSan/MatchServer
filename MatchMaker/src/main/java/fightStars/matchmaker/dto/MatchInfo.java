package fightStars.matchmaker.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MatchInfo(
	long userId,
	long characterId,
	long skinId,
	String connectionServerId,
	String mode
) {}
