package com.tradechatfiller;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

@ConfigGroup(TradeChatFillerConfig.GROUP)
public interface TradeChatFillerConfig extends Config
{
	String GROUP = "tradechatfiller";
	int MAX_MESSAGES = 20;

	@Range(
		min = 1,
		max = MAX_MESSAGES
	)
	@ConfigItem(
		keyName = "messageCount",
		name = "Message count",
		description = "How many times an incoming trade request is shown in the trade chat (1-20)",
		position = 0
	)
	default int messageCount()
	{
		return 8;
	}
}
