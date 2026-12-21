package lab.universe.orbit;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Optional;

public class ObjectId {

	public static final int MIN_LENGTH = 24;
	public static final int MAX_LENGTH = 64;
	public static final int DEFAULT_LENGTH = 32;

	static final int CREATION_DATE_TIME_LENGTH = 14;
	static final int MIN_RANDOM_LENGTH = 10;
	private static final DateTimeFormatter CREATION_DATE_TIME_FORMATTER =
		DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
	private static final char[] BASE62 =
		"0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();
	private static final SecureRandom SECURE_RANDOM = new SecureRandom();

	private final LocalDateTime creationDateTime;
	private final Environment environment;
	private final ServerInfo serverInfo;
	private final OriginServiceCode originServiceCode;
	private final String randomValue;
	private final String value;

	public ObjectId() {
		this(builder());
	}

	public ObjectId(int length) {
		this(builder().length(length));
	}

	private ObjectId(Builder builder) {
		validateLength(builder.length);

		this.creationDateTime = builder.creationDateTime;
		this.environment = builder.environment;
		this.serverInfo = builder.serverInfo;
		this.originServiceCode = builder.originServiceCode;

		String prefix = createPrefix();
		int randomLength = builder.length - prefix.length();
		validateRandomLength(randomLength);

		this.randomValue = generateBase62(randomLength);
		this.value = prefix + randomValue;
	}

	public static ObjectId create() {
		return builder().build();
	}

	public static ObjectId create(int length) {
		return builder().length(length).build();
	}

	public static Builder builder() {
		return new Builder();
	}

	static void validateLength(int length) {
		if (length < MIN_LENGTH || length > MAX_LENGTH) {
			throw new IllegalArgumentException(
				"ObjectId length must be between " + MIN_LENGTH + " and " + MAX_LENGTH + " characters."
			);
		}
	}

	static void validateRandomLength(int randomLength) {
		if (randomLength < MIN_RANDOM_LENGTH) {
			throw new IllegalArgumentException(
					"Optional components are too long. The random value must be at least "
							+ MIN_RANDOM_LENGTH + " characters."
			);
		}
	}

	private static String generateBase62(int length) {
		StringBuilder randomValue = new StringBuilder(length);
		for (int index = 0; index < length; index++) {
			randomValue.append(BASE62[SECURE_RANDOM.nextInt(BASE62.length)]);
		}
		return randomValue.toString();
	}

	public LocalDateTime getCreationDateTime() {
		return creationDateTime;
	}

	public Optional<Environment> getEnvironment() {
		return Optional.ofNullable(environment);
	}

	public Optional<ServerInfo> getServerInfo() {
		return Optional.ofNullable(serverInfo);
	}

	public Optional<OriginServiceCode> getOriginServiceCode() {
		return Optional.ofNullable(originServiceCode);
	}

	public String getRandomValue() {
		return randomValue;
	}

	public String getValue() {
		return value;
	}

	public int length() {
		return value.length();
	}

	@Override
	public String toString() {
		return value;
	}

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}
		if (!(object instanceof ObjectId objectId)) {
			return false;
		}
		return value.equals(objectId.value);
	}

	@Override
	public int hashCode() {
		return value.hashCode();
	}

	private String createPrefix() {
		StringBuilder prefix = new StringBuilder();
		prefix.append(creationDateTime.format(CREATION_DATE_TIME_FORMATTER));

		if (environment != null) {
			prefix.append(environment.getCode());
		}
		if (serverInfo != null) {
			prefix.append(serverInfo.getValue());
		}
		if (originServiceCode != null) {
			prefix.append(originServiceCode.getValue());
		}

		return prefix.toString();
	}

	public static final class Builder {

		private int length = DEFAULT_LENGTH;
		private LocalDateTime creationDateTime = LocalDateTime.now();
		private Environment environment;
		private ServerInfo serverInfo;
		private OriginServiceCode originServiceCode;

		private Builder() {
		}

		public Builder length(int length) {
			this.length = length;
			return this;
		}

		Builder creationDateTime(LocalDateTime creationDateTime) {
			this.creationDateTime = Objects.requireNonNull(creationDateTime, "Creation date and time is required.");
			return this;
		}

		public Builder environment(Environment environment) {
			this.environment = Objects.requireNonNull(environment, "Environment must not be null.");
			return this;
		}

		public Builder serverInfo(ServerInfo serverInfo) {
			this.serverInfo = Objects.requireNonNull(serverInfo, "Server information must not be null.");
			return this;
		}

		public Builder originServiceCode(OriginServiceCode originServiceCode) {
			this.originServiceCode = Objects.requireNonNull(
					originServiceCode,
					"Origin service code must not be null."
			);
			return this;
		}

		public ObjectId build() {
			return new ObjectId(this);
		}
	}
}
