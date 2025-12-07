plugins {
    kotlin("jvm") version "2.0.0"
}

group = "com.inteleonyx"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    //JDA
    implementation("net.dv8tion:JDA:5.1.0")
    implementation("club.minnced:discord-webhooks:0.8.4")
    //Database
    implementation("com.zaxxer:HikariCP:5.1.0")
    implementation("org.mariadb.jdbc:mariadb-java-client:2.7.4")
    //Okhttp
    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    implementation("com.typesafe:config:1.4.3")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}