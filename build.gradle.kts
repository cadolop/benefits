plugins {
	java
	war
	id("org.springframework.boot") version "3.3.4"
	id("io.spring.dependency-management") version "1.1.6"
}

group = "com.olimpica"
version = "0.0.1"

java {
	sourceCompatibility = JavaVersion.VERSION_17
}

repositories {
	mavenCentral()
}

val isLocal: Boolean = project.hasProperty("local")

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-web") {
        exclude(group = "org.apache.tomcat.embed", module = "tomcat-embed-jasper")
    }

    if (isLocal) {
        runtimeOnly("org.springframework.boot:spring-boot-starter-tomcat")
    } else {
        providedRuntime("org.springframework.boot:spring-boot-starter-tomcat")
    }

    compileOnly("jakarta.platform:jakarta.jakartaee-api:10.0.0")
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
	implementation("org.springframework.boot:spring-boot-starter-security")
	implementation("com.google.guava:guava:33.1.0-jre")
	runtimeOnly("com.microsoft.sqlserver:mssql-jdbc")
	runtimeOnly("net.sf.jt400:jt400:20.0.7")
    runtimeOnly("com.h2database:h2:2.2.224")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.5.0")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

tasks.war {
	archiveFileName.set("benefits.war")
}
