package com.tradechatfiller;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.events.ChatMessage;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

@Slf4j
@PluginDescriptor(
	name = "Trade Chat Filler",
	description = "Fills the trade chat with incoming trade requests so they are easy to click",
	tags = {"trade", "chat", "runner", "running", "bones", "prayer", "runecrafting"}
)
public class TradeChatFillerPlugin extends Plugin
{
	@Inject
	private Client client;

	@Inject
	private TradeChatFillerConfig config;

	/**
	 * Set while we are re-adding a trade request, since addChatMessage fires
	 * another ChatMessage event that we must not duplicate again.
	 */
	private boolean filling;

	@Override
	protected void shutDown()
	{
		filling = false;
	}

	@Subscribe
	public void onChatMessage(ChatMessage event)
	{
		if (filling || event.getType() != ChatMessageType.TRADEREQ)
		{
			return;
		}

		// The original request is already one of the lines shown
		int copies = Math.min(config.messageCount(), TradeChatFillerConfig.MAX_MESSAGES) - 1;
		if (copies <= 0)
		{
			return;
		}

		log.debug("Filling trade chat with {} copies of trade request from {}", copies, event.getName());

		filling = true;
		try
		{
			for (int i = 0; i < copies; i++)
			{
				client.addChatMessage(event.getType(), event.getName(), event.getMessage(), event.getSender());
			}
		}
		finally
		{
			filling = false;
		}
	}

	@Provides
	TradeChatFillerConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(TradeChatFillerConfig.class);
	}
}
