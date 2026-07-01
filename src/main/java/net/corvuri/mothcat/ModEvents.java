package net.corvuri.mothcat;

import net.corvuri.mothcat.entity.ModEntityTypes;
import net.corvuri.mothcat.entity.custom.MothcatEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "mothcat", bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(
                ModEntityTypes.MOTHCAT.get(),
                MothcatEntity.createAttributes().build()
        );
    }
}
