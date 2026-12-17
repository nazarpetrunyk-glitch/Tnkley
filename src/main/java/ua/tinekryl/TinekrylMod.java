package ua.tinekryl;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class TinekrylMod implements ModInitializer {
    public static final String MOD_ID = "tinekryl";

    public static final ResourceKey<EntityType<?>> TINEKRYL_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "tinekryl"));

    public static final EntityType<TinekrylEntity> TINEKRYL = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, TINEKRYL_KEY,
            EntityType.Builder.of(TinekrylEntity::new, MobCategory.CREATURE)
                    .sized(1.6f, 1.4f)
                    .passengerAttachments(1.3f)
                    .clientTrackingRange(10)
                    .build(TINEKRYL_KEY));

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(TINEKRYL, TinekrylEntity.createAttributes());
        WorldRules.init();
    }
}
