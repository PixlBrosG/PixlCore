package dev.pixl.plugin.pixlcore.core;

public final class Permissions
{
	private static final String ROOT = "pixlcore";

	private static String of(String suffix)
	{
		return ROOT + "." + suffix;
	}

	// Top-level perms
	public static final String ADMIN = of("admin");
	public static final String STAFF = of("staff");

	public static final class Moderation
	{
		public static final String ROOT = of("moderation");
		public static final String MUTE = of("moderation.mute");
		public static final String UNMUTE = of("moderation.unmute");
	}

	public static final String DISCORD = of("discord");
	public static final String RULES = of("rules");

	public static final class Rename
	{
		public static final String ROOT = of("rename");
		public static final String FORMATTED = of("rename.formatted");
	}

	private Permissions() {}
}
