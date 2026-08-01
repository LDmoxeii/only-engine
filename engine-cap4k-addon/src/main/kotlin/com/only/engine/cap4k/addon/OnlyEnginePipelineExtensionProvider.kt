package com.only.engine.cap4k.addon

import com.only.engine.cap4k.addon.translation.OnlyEngineEnumTranslationAddonProvider
import com.only.engine.cap4k.addon.validation.OnlyEngineValidatorAddonProvider
import com.only4.cap4k.plugin.pipeline.api.PIPELINE_EXTENSION_SPI_VERSION
import com.only4.cap4k.plugin.pipeline.api.PipelineContribution
import com.only4.cap4k.plugin.pipeline.api.PipelineExtensionDescriptor
import com.only4.cap4k.plugin.pipeline.api.PipelineExtensionProvider

class OnlyEnginePipelineExtensionProvider : PipelineExtensionProvider {
    override val descriptor: PipelineExtensionDescriptor = PipelineExtensionDescriptor(
        id = "only-engine",
        spiVersion = PIPELINE_EXTENSION_SPI_VERSION,
        displayName = "only-engine",
    )

    override val contributions: List<PipelineContribution> = listOf(
        OnlyEngineEnumTranslationAddonProvider(),
        OnlyEngineValidatorAddonProvider(),
    )
}
