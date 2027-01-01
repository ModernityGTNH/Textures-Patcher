plugins {
    id("com.gtnewhorizons.gtnhconvention")
}

version = "1.1.0"

tasks.withType<org.gradle.api.tasks.bundling.Jar>().configureEach {
    exclude("mcp/mobius/**")
    exclude("binnie/**")
    exclude("crazypants/**")
    exclude("mods/**")
    exclude("thaumcraft/**")
    exclude("com/kentington/**")
    exclude("twilightforest/**")
    exclude("chylex/**")
}
