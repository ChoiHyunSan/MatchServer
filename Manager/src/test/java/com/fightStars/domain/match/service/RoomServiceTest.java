package com.fightStars.domain.match.service;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fightStars.domain.match.implement.GameServerSelector;
import com.fightStars.global.security.JwtProvider;

@ExtendWith(MockitoExtension.class)
class RoomServiceTest {

	@Mock
	GameServerSelector gameServerSelector;

	@Mock
	JwtProvider jwtProvider;

	@InjectMocks
	RoomService roomService;

	@Nested
	class DispatchRoomCreate {


	}
}
