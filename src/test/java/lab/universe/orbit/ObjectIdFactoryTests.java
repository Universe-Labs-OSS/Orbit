package lab.universe.orbit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.logging.Logger;

import org.junit.jupiter.api.Test;

class ObjectIdFactoryTests {

	private static final Logger log = Logger.getLogger(ObjectIdFactoryTests.class.getName());

	@Test
	void createsObjectIdWithStoredServerInfoAndLength() {
		ObjectIdFactory factory = new ObjectIdFactory(new ServerInfo("A01"), 32);

		ObjectId objectId = factory.create();
		log.info(() -> "Generated ObjectId from factory: " + objectId);

		assertThat(objectId).hasToString(objectId.getValue());
		assertThat(objectId.length()).isEqualTo(32);
		assertThat(objectId.getServerInfo()).contains(new ServerInfo("A01"));
		assertThat(factory.getServerInfo()).isEqualTo(new ServerInfo("A01"));
		assertThat(factory.getLength()).isEqualTo(32);
	}

	@Test
	void createsObjectIdWithOptionalEnvironmentAndOriginServiceCode() {
		ObjectIdFactory factory = new ObjectIdFactory(new ServerInfo("A01"), 32);

		ObjectId objectId = factory.create(
				Environment.PRODUCTION,
				new OriginServiceCode("ORDR")
		);
		log.info(() -> "Generated ObjectId with factory options: " + objectId);

		assertThat(objectId.length()).isEqualTo(32);
		assertThat(objectId.getEnvironment()).contains(Environment.PRODUCTION);
		assertThat(objectId.getOriginServiceCode()).contains(new OriginServiceCode("ORDR"));
		assertThat(objectId.getRandomValue()).hasSize(10);
	}

	@Test
	void createsObjectIdsWithEachOptionalFactoryArgument() {
		ObjectIdFactory factory = new ObjectIdFactory(new ServerInfo("A01"), 32);

		ObjectId environmentObjectId = factory.create(Environment.STAGING);
		ObjectId serviceObjectId = factory.create(new OriginServiceCode("PAY"));

		assertThat(environmentObjectId.getEnvironment()).contains(Environment.STAGING);
		assertThat(environmentObjectId.getOriginServiceCode()).isEmpty();
		assertThat(serviceObjectId.getEnvironment()).isEmpty();
		assertThat(serviceObjectId.getOriginServiceCode()).contains(new OriginServiceCode("PAY"));
	}

	@Test
	void rejectsFactoryLengthThatCannotGuaranteeMinimumRandomValue() {
		assertThatThrownBy(() -> new ObjectIdFactory(new ServerInfo("A01"), 24))
				.isInstanceOf(IllegalArgumentException.class)
				.hasMessageContaining("random value must be at least 10 characters");
	}

	@Test
	void rejectsNullServerInformation() {
		assertThatThrownBy(() -> new ObjectIdFactory(null, 32))
				.isInstanceOf(NullPointerException.class)
				.hasMessage("Server information is required.");
	}

	@Test
	void rejectsOptionalValuesThatDoNotFitFactoryLength() {
		ObjectIdFactory factory = new ObjectIdFactory(new ServerInfo("A01"), 28);

		assertThatThrownBy(() -> factory.create(
				Environment.PRODUCTION,
				new OriginServiceCode("ORDR")
		))
				.isInstanceOf(IllegalArgumentException.class)
				.hasMessageContaining("random value must be at least 10 characters");
	}
}
