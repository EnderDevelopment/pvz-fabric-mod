package com.enderdevelopment.pvz;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {
    public static final EntityType<PvzZombie> PVZ_ZOMBIE = register("pvz_zombie", EntityType.Builder.of(PvzZombie::new, MobCategory.MONSTER).sized(0.6f, 1.95f));
    public static final EntityType<ConeheadZombie> CONEHEAD_ZOMBIE = register("conehead_zombie", EntityType.Builder.of(ConeheadZombie::new, MobCategory.MONSTER).sized(0.6f, 2.25f));

    private ModEntities() {}

    private static <T extends net.minecraft.world.entity.Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(PvzMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void init() {
        FabricDefaultAttributeRegistry.register(PVZ_ZOMBIE, PvzZombie.createAttributes());
        FabricDefaultAttributeRegistry.register(CONEHEAD_ZOMBIE, ConeheadZombie.createAttributes());
    }
}
