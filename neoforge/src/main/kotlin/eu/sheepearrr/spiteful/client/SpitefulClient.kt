package eu.sheepearrr.spiteful.client

import eu.sheepearrr.spiteful.Constants
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.Screen
import net.minecraft.client.gui.screens.TitleScreen
import net.neoforged.api.distmarker.Dist
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.ModLoadingContext
import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.client.gui.IConfigScreenFactory
import net.neoforged.neoforge.common.NeoForge

@Mod(value = Constants.MOD_ID, dist = [Dist.CLIENT])
class SpitefulClient(modBus: IEventBus, container: ModContainer) {
    init {
        CommonClientObject.init()
        modBus.register(SpitefulClientModEvents::class.java)
        SpitefulConfig.HANDLER.load()
        NeoForge.EVENT_BUS.register(SpitefulClientEvents::class.java)
        ModLoadingContext.get().registerExtensionPoint(IConfigScreenFactory::class.java) {
            IConfigScreenFactory { client, parent ->
                SpitefulConfig.build().generateScreen(parent)
            }
        }
    }
}