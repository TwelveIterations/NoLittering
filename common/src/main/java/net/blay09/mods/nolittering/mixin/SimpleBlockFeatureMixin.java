package net.blay09.mods.nolittering.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.blay09.mods.nolittering.NoLitteringConfig;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SimpleBlockFeature.class)
public class SimpleBlockFeatureMixin {
    @ModifyExpressionValue(method = "place", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/feature/stateproviders/BlockStateProvider;getOptionalState(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"))
    private @Nullable BlockState preventLitterPlacement(@Nullable BlockState state) {
        if (state != null && state.is(Blocks.LEAF_LITTER) && NoLitteringConfig.getActive().disableLitterInWorldGeneration) {
            return null;
        }
        return state;
    }
}
