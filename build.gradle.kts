plugins {
    id("com.gtnewhorizons.gtnhconvention")
}

version = "1.0.8"

tasks.withType<org.gradle.api.tasks.bundling.Jar>().configureEach {
    exclude("mcp/mobius/**")
    exclude("binnie/**")
}
