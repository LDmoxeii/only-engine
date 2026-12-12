package com.only.engine.cap4k.addon

import com.only.engine.cap4k.addon.translation.OnlyEngineEnumTranslationAddonProvider
import com.only4.keel.plugin.pipeline.api.PIPELINE_EXTENSION_SPI_VERSION
import com.only4.keel.plugin.pipeline.api.PipelineContribution
import com.only4.keel.plugin.pipeline.api.PipelineExtensionDescriptor
import com.only4.keel.plugin.pipeline.api.PipelineExtensionProvider

class OnlyEnginePipelineExtensionProvider : PipelineExtensionProvider {
    override val descriptor: PipelineExtensionDescriptor = PipelineExtensionDescriptor(
        id = "only-engine",
        spiVersion = PIPELINE_EXTENSION_SPI_VERSION,
        displayName = "only-engine",
    )

    override val contributions: List<PipelineContribution> = listOf(OnlyEngineEnumTranslationAddonProvider())
}
