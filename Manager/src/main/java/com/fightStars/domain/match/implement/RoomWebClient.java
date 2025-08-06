package com.fightStars.domain.match.implement;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.fightStars.domain.match.dto.request.RoomCreateRequest;
import com.fightStars.domain.match.dto.response.RoomCreateResponse;
import com.fightStars.global.security.JwtProvider;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@AllArgsConstructor
public class RoomWebClient {

	private final JwtProvider jwtProvider;

	public RoomCreateResponse createRoomRequest(String url, RoomCreateRequest request){
		WebClient webClient = WebClient.builder()
			.baseUrl(url)
			.build();

		return webClient.post()
			.uri("/create-room")
			.header("Authorization", "Bearer " + jwtProvider.createServerTokens())
			.bodyValue(request)
			.retrieve()
			.bodyToMono(RoomCreateResponse.class)
			.doOnError(e -> log.info("WebClient error", e)) // 예외 확인
			.block();
	}
}
