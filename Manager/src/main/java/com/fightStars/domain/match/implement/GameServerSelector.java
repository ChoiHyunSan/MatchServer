package com.fightStars.domain.match.implement;

import java.io.InputStream;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.core.io.ClassPathResource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fightStars.domain.match.dto.GameServerInfo;
import com.fightStars.domain.match.dto.response.StatusResponse;
import com.fightStars.domain.match.exception.RoomErrorCode;
import com.fightStars.global.exception.BusinessException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class GameServerSelector {

	private final List<GameServerInfo> servers = new CopyOnWriteArrayList<>();
	private final ObjectMapper objectMapper = new ObjectMapper();
	private final RestTemplate restTemplate = new RestTemplate();

	public GameServerSelector() {
		loadServerList("game_servers.json");
		updateServerStatuses();

		log.info("Loaded {} game servers", servers.size());
	}

	private void loadServerList(String path) {
		try (InputStream is = new ClassPathResource(path).getInputStream()) {
			List<GameServerInfo> list = objectMapper.readValue(is, new TypeReference<>() {});
			servers.addAll(list);
		} catch (Exception e) {
			log.error("Failed to load server list", e);
		}
	}

	public String pick() {
		return servers.stream()
			.filter(GameServerInfo::isAlive)
			.min(Comparator.comparingInt(GameServerInfo::getCurrentRoomCount))
			.map(GameServerInfo::getBaseUrl)
			.orElseThrow(() -> new BusinessException(RoomErrorCode.SERVER_ERROR));
	}

	@Scheduled(fixedRate = 3000)
	public void updateServerStatuses() {
		for (var server : servers) {
			try {
				String url = server.getBaseUrl() + "/status";
				StatusResponse status = restTemplate.getForObject(url, StatusResponse.class);
				if (status != null && status.isAlive()) {
					server.setAlive(true);
					server.setCurrentRoomCount(status.currentRoomCount());
				} else {
					server.setAlive(false);
				}
			} catch (Exception e) {
				server.setAlive(false);
				log.warn("Status check failed for: {}", server.getBaseUrl());
			}
		}
	}
}
