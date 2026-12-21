package lab.universe.orbit;

import java.util.Objects;

public class ObjectIdFactory {

	private final ServerInfo serverInfo;
	private final int length;

	public ObjectIdFactory(ServerInfo serverInfo, int length) {
		this.serverInfo = Objects.requireNonNull(serverInfo, "Server information is required.");
		ObjectId.validateLength(length);
		ObjectId.validateRandomLength(
			length - ObjectId.CREATION_DATE_TIME_LENGTH - serverInfo.getValue().length()
		);
		this.length = length;
	}

	public ObjectId create() {
		return baseBuilder().build();
	}

	public ObjectId create(Environment environment) {
		return baseBuilder()
			.environment(environment)
			.build();
	}

	public ObjectId create(OriginServiceCode originServiceCode) {
		return baseBuilder()
			.originServiceCode(originServiceCode)
			.build();
	}

	public ObjectId create(Environment environment, OriginServiceCode originServiceCode) {
		return baseBuilder()
			.environment(environment)
			.originServiceCode(originServiceCode)
			.build();
	}

	public ServerInfo getServerInfo() {
		return serverInfo;
	}

	public int getLength() {
		return length;
	}

	private ObjectId.Builder baseBuilder() {
		return ObjectId.builder()
			.length(length)
			.serverInfo(serverInfo);
	}
}
