package com.longerdays.test;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;

public class LongerDaysTest implements FabricClientGameTest {
	@Override
	public void runTest(ClientGameTestContext context) {
		try (TestSingleplayerContext world = context.worldBuilder().create()) {
			TestServerContext server = world.getServer();
			server.runCommand("gamerule advance_time true");

			server.runCommand("time set noon");
			long day = measure(context, server);
			check(day == 100, "Day: expected 100 clock ticks, got " + day);
			context.takeScreenshot("noon");

			server.runCommand("time set midnight");
			long night = measure(context, server);
			check(night == 400, "Night: expected 400 clock ticks, got " + night);
			context.takeScreenshot("midnight");

			System.out.println("Longer Days test passed: day " + day + ", night " + night);
		}
	}

	private static long measure(ClientGameTestContext context, TestServerContext server) {
		context.waitTicks(10);
		long start = server.computeOnServer(s -> s.overworld().getOverworldClockTime());
		context.waitTicks(400);
		return server.computeOnServer(s -> s.overworld().getOverworldClockTime()) - start;
	}

	private static void check(boolean passed, String message) {
		if (!passed) {
			throw new AssertionError(message);
		}
	}
}
