package fuzs.letmesleep.common.init;

import fuzs.letmesleep.common.LetMeSleep;
import fuzs.letmesleep.common.world.effect.MobEffectTemplate;
import fuzs.multiloaderdataextensions.common.api.v2.DataMapRegistrar;
import fuzs.multiloaderdataextensions.common.api.v2.DataMapToken;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;

public class ModRegistry {
    public static final DataMapToken<MobEffect, MobEffectTemplate> WAKE_UP_EFFECTS_DATA_MAP_TYPE = DataMapRegistrar.register(
            LetMeSleep.id("wake_up_effects"),
            Registries.MOB_EFFECT,
            MobEffectTemplate.CODEC);

    public static void bootstrap() {
        // NO-OP
    }
}
