package com.junfengtech.connected_car_backend_platform;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
class ConnectedCarBackendPlatformApplicationTests {

	@Test
	void applicationNameShouldBeStable() {
		assertEquals("ConnectedCarBackendPlatformApplication",
				ConnectedCarBackendPlatformApplication.class.getSimpleName());
	}

}
