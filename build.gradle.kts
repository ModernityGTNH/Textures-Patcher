plugins {
    id("com.gtnewhorizons.gtnhconvention")
}

version = "1.0.7"

tasks.withType<org.gradle.api.tasks.bundling.Jar>().configureEach {
    exclude("mcp/mobius/**")
}
