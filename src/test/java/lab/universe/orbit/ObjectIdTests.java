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
		assertThat(objectId.getCreationDateTime()).isEqualTo(CREATION_DATE_TIME);
		assertThat(objectId.getEnvironment()).isEmpty();
		assertThat(objectId.getServerInfo()).isEmpty();
		assertThat(objectId.getOriginServiceCode()).isEmpty();
	}

	@Test
	void createsObjectIdsUsingConstructorsAndDefaultFactoryMethod() {
		ObjectId defaultConstructorId = new ObjectId();
		ObjectId lengthConstructorId = new ObjectId(24);
		ObjectId defaultFactoryId = ObjectId.create();

		assertThat(defaultConstructorId.length()).isEqualTo(ObjectId.DEFAULT_LENGTH);
		assertThat(lengthConstructorId.length()).isEqualTo(ObjectId.MIN_LENGTH);
		assertThat(defaultFactoryId.length()).isEqualTo(ObjectId.DEFAULT_LENGTH);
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

	@Test
	void rejectsNullBuilderComponents() {
		assertThatThrownBy(() -> ObjectId.builder().creationDateTime(null))
				.isInstanceOf(NullPointerException.class)
				.hasMessage("Creation date and time is required.");
		assertThatThrownBy(() -> ObjectId.builder().environment(null))
				.isInstanceOf(NullPointerException.class)
				.hasMessage("Environment must not be null.");
		assertThatThrownBy(() -> ObjectId.builder().serverInfo(null))
				.isInstanceOf(NullPointerException.class)
				.hasMessage("Server information must not be null.");
		assertThatThrownBy(() -> ObjectId.builder().originServiceCode(null))
				.isInstanceOf(NullPointerException.class)
				.hasMessage("Origin service code must not be null.");
	}

	@Test
	void comparesObjectIdsByGeneratedValue() {
		ObjectId objectId = ObjectId.create();

		assertThat(objectId).isEqualTo(objectId);
		assertThat(objectId).isNotEqualTo(null);
		assertThat(objectId).isNotEqualTo("not-an-object-id");
		assertThat(objectId).isNotEqualTo(ObjectId.create());
		assertThat(objectId.hashCode()).isEqualTo(objectId.getValue().hashCode());
		assertThat(objectId.getValue()).isEqualTo(objectId.toString());
	}
}
