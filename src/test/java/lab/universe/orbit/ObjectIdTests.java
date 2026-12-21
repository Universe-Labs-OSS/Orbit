package lab.universe.orbit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDateTime;
import java.util.logging.Logger;

import org.junit.jupiter.api.Test;

class ObjectIdTests {

	private static final Logger log = Logger.getLogger(ObjectIdTests.class.getName());
	private static final LocalDateTime CREATION_DATE_TIME = LocalDateTime.of(2026, 12, 21, 21, 30, 45);

	@Test
	void createsMinimumLengthObjectIdWithRequiredValues() {
		ObjectId objectId = ObjectId.builder()
				.length(24)
				.creationDateTime(CREATION_DATE_TIME)
				.build();
		log.info(() -> "Generated minimum-length ObjectId: " + objectId);

		assertThat(objectId.toString()).hasSize(24);
		assertThat(objectId.toString()).startsWith("20261221213045");
		assertThat(objectId.getRandomValue()).hasSize(10).matches("[0-9A-Za-z]+");
	}

	@Test
	void createsObjectIdWithOptionalValues() {
		ObjectId objectId = ObjectId.builder()
				.length(32)
				.creationDateTime(CREATION_DATE_TIME)
				.environment(Environment.PRODUCTION)
				.serverInfo(new ServerInfo("A01"))
				.originServiceCode(new OriginServiceCode("ORDR"))
				.build();
		log.info(() -> "Generated ObjectId with optional components: " + objectId);

		assertThat(objectId.toString()).hasSize(32);
		assertThat(objectId.toString()).startsWith("20261221213045PA01ORDR");
		assertThat(objectId.getRandomValue()).hasSize(10).matches("[0-9A-Za-z]+");
		assertThat(objectId.getEnvironment()).contains(Environment.PRODUCTION);
		assertThat(objectId.getServerInfo()).contains(new ServerInfo("A01"));
		assertThat(objectId.getOriginServiceCode()).contains(new OriginServiceCode("ORDR"));
	}

	@Test
	void createsMaximumLengthObjectId() {
		ObjectId objectId = ObjectId.create(64);
		log.info(() -> "Generated maximum-length ObjectId: " + objectId);

		assertThat(objectId.toString()).hasSize(64).matches("[0-9A-Za-z]+");
	}

	@Test
	void rejectsLengthOutsideAllowedRange() {
		assertThatThrownBy(() -> ObjectId.create(23))
				.isInstanceOf(IllegalArgumentException.class);
		assertThatThrownBy(() -> ObjectId.create(65))
				.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void rejectsOptionalValuesThatLeaveTooLittleRandomSpace() {
		assertThatThrownBy(() -> ObjectId.builder()
				.length(24)
				.serverInfo(new ServerInfo("A01"))
				.build())
				.isInstanceOf(IllegalArgumentException.class)
				.hasMessageContaining("random value must be at least 10 characters");
	}

	@Test
	void rejectsNonBase62ComponentValues() {
		assertThatThrownBy(() -> new ServerInfo("server-01"))
				.isInstanceOf(IllegalArgumentException.class);
		assertThatThrownBy(() -> new OriginServiceCode("주문"))
				.isInstanceOf(IllegalArgumentException.class);
	}
}
