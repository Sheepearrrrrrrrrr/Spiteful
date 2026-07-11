package eu.sheepearrr.spiteful.client.config

import com.terraformersmc.modmenu.api.ConfigScreenFactory
import com.terraformersmc.modmenu.api.ModMenuApi

class SpitefulModMenuIntegration : ModMenuApi {
    override fun getModConfigScreenFactory(): ConfigScreenFactory<*> =
        { parent -> SpitefulConfig.build().generateScreen(parent) }
}