package dev.decduck.worldrandom;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Per-world secret that replaces the world seed for everything except terrain.
 * Stored next to level.dat so generation stays consistent across restarts.
 */
public final class WorldSecret {
	private static final Logger LOGGER = LoggerFactory.getLogger("worldrandom");
	private static final String FILE_NAME = "worldrandom.secret";

	private static final long DOMAIN_STRUCTURES = 0x5354525543545552L;
	private static final long DOMAIN_STRUCTURE_SALTS = 0x53414c5453414c54L;
	private static final long DOMAIN_RINGS = 0x52494e4752494e47L;
	private static final long DOMAIN_DECORATION = 0x4445434f52415445L;
	private static final long DOMAIN_ORES = 0x4f5245534f524553L;
	private static final long DOMAIN_SLIMES = 0x534c494d45534c4dL;

	private record Keys(
		long structures,
		long structureSalts,
		long rings,
		long decoration,
		long slimes,
		PositionalRandomFactory oreNoise,
		PositionalRandomFactory oreVeins
	) {
		static Keys from(final long secret) {
			PositionalRandomFactory ores = new XoroshiroRandomSource(derive(secret, DOMAIN_ORES)).forkPositional();
			return new Keys(
				derive(secret, DOMAIN_STRUCTURES),
				derive(secret, DOMAIN_STRUCTURE_SALTS),
				derive(secret, DOMAIN_RINGS),
				derive(secret, DOMAIN_DECORATION),
				derive(secret, DOMAIN_SLIMES),
				ores,
				ores.fromHashOf("minecraft:ore").forkPositional()
			);
		}
	}

	private static volatile Keys keys;

	private WorldSecret() {
	}

	public static void load(final Path worldRoot) {
		Path file = worldRoot.resolve(FILE_NAME);
		long secret;
		try {
			if (Files.exists(file)) {
				secret = Long.parseUnsignedLong(Files.readString(file, StandardCharsets.UTF_8).trim(), 16);
				LOGGER.info("Loaded world generation secret from {}", file);
			} else {
				secret = new SecureRandom().nextLong();
				Files.writeString(file, Long.toHexString(secret) + "\n", StandardCharsets.UTF_8);
				LOGGER.info("Generated new world generation secret at {}", file);
			}
		} catch (IOException | NumberFormatException e) {
			// Never fall back to a fresh secret here: it would silently break structures across chunk borders.
			throw new IllegalStateException("Failed to read or create " + file, e);
		}

		keys = Keys.from(secret);
	}

	private static Keys keys() {
		Keys current = keys;
		if (current == null) {
			throw new IllegalStateException("worldrandom secret used before the server loaded its levels");
		}

		return current;
	}

	/** Replacement for the level seed anywhere structures are placed or built. */
	public static long structureLevelSeed(final long levelSeed) {
		return derive(keys().structures(), levelSeed);
	}

	/** Independent placement seed per structure set, so locating one structure type reveals nothing about another. */
	public static long structurePlacementSeed(final int salt) {
		return derive(keys().structures(), salt);
	}

	public static int structureSalt(final int salt) {
		return (int)derive(keys().structureSalts(), salt);
	}

	public static long ringSeed(final long seed) {
		return derive(keys().rings(), seed);
	}

	public static long decorationSeed(final long seed) {
		return derive(keys().decoration(), seed);
	}

	public static long slimeSeed(final long seed) {
		return derive(keys().slimes(), seed);
	}

	public static PositionalRandomFactory oreNoiseRandom() {
		return keys().oreNoise();
	}

	public static PositionalRandomFactory oreVeinRandom() {
		return keys().oreVeins();
	}

	private static long derive(final long key, final long value) {
		return mix(key ^ mix(value + 0x9E3779B97F4A7C15L));
	}

	// SplitMix64 finaliser
	private static long mix(long z) {
		z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
		z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
		return z ^ (z >>> 31);
	}
}
