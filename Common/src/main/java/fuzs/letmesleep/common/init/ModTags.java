package fuzs.letmesleep.common.init;

import fuzs.letmesleep.common.LetMeSleep;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.dimension.DimensionType;

public class ModTags {
    public static class EntityTypes {
        public static final TagKey<EntityType<?>> NEVER_PREVENTS_PLAYER_REST_ENTITY_TYPE_TAG = register(
                "never_prevents_player_rest");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, LetMeSleep.id(name));
        }
    }

    public static class DamageTypes {
        public static final TagKey<DamageType> NO_SLEEPING_INTERRUPTION_DAMAGE_TYPE_TAG = register(
                "no_sleeping_interruption");

        private static TagKey<DamageType> register(String name) {
            return TagKey.create(Registries.DAMAGE_TYPE, LetMeSleep.id(name));
        }
    }

    public static class MobEffects {
        public static final TagKey<MobEffect> CLEARED_WHEN_WAKING_UP_MOB_EFFECT_TAG = register(
                "cleared_when_waking_up");

        private static TagKey<MobEffect> register(String name) {
            return TagKey.create(Registries.MOB_EFFECT, LetMeSleep.id(name));
        }
    }

    public static class DimensionTypes {
        public static final TagKey<DimensionType> OVERRIDES_BED_RULE_DIMENSION_TYPE_TAG = register(
                "overrides_bed_rule");

        private static TagKey<DimensionType> register(String name) {
            return TagKey.create(Registries.DIMENSION_TYPE, LetMeSleep.id(name));
        }
    }
}
