package net.mofusya.randomly_exploding_mobs.mixin;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import net.mofusya.randomly_exploding_mobs.C;
import net.mofusya.randomly_exploding_mobs.config.ServerConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin({LivingEntity.class})
public abstract class LivingEntityMixin {

    @Unique
    private int explodeTick$randomlyExplodingMobs = -1;

    @Inject(method = "tick", at = @At("HEAD"))
    private void tick(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (self.level().isClientSide) return;

        JsonObject json = ServerConfig.SERVER.get();
        boolean changed = false;

        int explodeMinTick = GsonHelper.getAsInt(json, C.EXPLODE_MIN_TICk);
        if (explodeMinTick < 0) {
            explodeMinTick = 0;
            json.addProperty(C.EXPLODE_MIN_TICk, 0);
            changed = true;
        }

        int explodeMaxTick = GsonHelper.getAsInt(json, C.EXPLODE_MAX_TICk);
        if (explodeMaxTick < 0) {
            explodeMaxTick = 0;
            json.addProperty(C.EXPLODE_MAX_TICk, 0);
            changed = true;
        }

        List<? extends EntityType<?>> excludeMobs = GsonHelper.getAsJsonArray(json, C.EXCLUDED_MOBS).asList().stream().map(JsonElement::getAsString).map(ResourceLocation::new).map(ForgeRegistries.ENTITY_TYPES::getValue).toList();
        if (excludeMobs.contains(self.getType())) return;

        if (this.explodeTick$randomlyExplodingMobs == 0) {
            ServerLevel server = (ServerLevel) self.level();
            self.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 10, 4, false, false));
            server.explode(self, self.getX(), self.getY(), self.getZ(), 4f, Level.ExplosionInteraction.MOB);
            this.explodeTick$randomlyExplodingMobs = Mth.nextInt(RandomSource.create(), explodeMinTick, explodeMaxTick);
        } else if (this.explodeTick$randomlyExplodingMobs > 0) {
            this.explodeTick$randomlyExplodingMobs--;
        } else if (this.explodeTick$randomlyExplodingMobs == -1) {
            this.explodeTick$randomlyExplodingMobs = Mth.nextInt(RandomSource.create(), explodeMinTick, explodeMaxTick);
        }

        if (changed) {
            ServerConfig.SERVER.save();
        }
    }
}
