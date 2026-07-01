package net.corvuri.mothcat.entity;

import net.corvuri.mothcat.MothCat;
import net.corvuri.mothcat.entity.custom.MothcatEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntityTypes {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MothCat.MODID);

    public static final RegistryObject<EntityType<MothcatEntity>> MOTHCAT =
            ENTITY_TYPES.register("mothcat",
                    () -> EntityType.Builder.of(MothcatEntity::new, MobCategory.CREATURE)
                            .sized(0.6f, 0.6f)
                            .build("mothcat:mothcat"));
}