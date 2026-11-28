package com.tradechatfiller;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class TradeChatFillerPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(TradeChatFillerPlugin.class);
		RuneLite.main(args);
	}
}
