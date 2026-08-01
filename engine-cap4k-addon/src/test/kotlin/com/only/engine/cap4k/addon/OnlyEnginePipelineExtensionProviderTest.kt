package com.only.engine.cap4k.addon

import com.only4.cap4k.plugin.pipeline.api.ArtifactAddonProvider
import com.only4.cap4k.plugin.pipeline.api.PIPELINE_EXTENSION_SPI_VERSION
import com.only4.cap4k.plugin.pipeline.api.PipelineExtensionProvider
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.util.ServiceLoader

class OnlyEnginePipelineExtensionProviderTest {

    @Test
    fun `declares supported SPI and artifact addon contributions`() {
        val provider = OnlyEnginePipelineExtensionProvider()

        assertEquals("only-engine", provider.descriptor.id)
        assertEquals(PIPELINE_EXTENSION_SPI_VERSION, provider.descriptor.spiVersion)
        assertEquals("only-engine", provider.descriptor.displayName)
        assertEquals(
            listOf("only-engine-enum-translation", "only-engine-validator"),
            provider.contributions.filterIsInstance<ArtifactAddonProvider>().map { it.id },
        )
    }

    @Test
    fun `service loader metadata registers pipeline extension root`() {
        val providers = ServiceLoader.load(PipelineExtensionProvider::class.java).toList()

        assertEquals(listOf("only-engine"), providers.map { it.descriptor.id })
        assertEquals(
            listOf("only-engine-enum-translation", "only-engine-validator"),
            providers.single().contributions
                .filterIsInstance<ArtifactAddonProvider>()
                .map { it.id },
        )
    }
}
