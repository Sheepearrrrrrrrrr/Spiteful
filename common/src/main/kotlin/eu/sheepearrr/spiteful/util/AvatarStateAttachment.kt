package eu.sheepearrr.spiteful.util

import net.minecraft.world.entity.Avatar
import net.minecraft.world.entity.LivingEntity

interface AvatarStateAttachment {
    fun `spiteful$getEntity`() : Avatar
    fun `spiteful$setEntity`(entity: Avatar)
}