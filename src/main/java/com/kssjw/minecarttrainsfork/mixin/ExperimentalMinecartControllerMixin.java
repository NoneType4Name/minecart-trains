package com.kssjw.minecarttrainsfork.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.block.enums.RailShape;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.ExperimentalMinecartController;
import net.minecraft.entity.vehicle.MinecartController;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ExperimentalMinecartController.class)
public abstract class ExperimentalMinecartControllerMixin
    extends MinecartController {
  protected ExperimentalMinecartControllerMixin(AbstractMinecartEntity mc) {
    super(mc);
  }

  @Inject(method = "calcNewHorizontalVelocity", at = @At("HEAD"),
          cancellable = true)
  public void
  _calcNewHorizontalVelocity(ServerWorld world, Vec3d horizontalVelocity,
                             BlockPos pos, BlockState railState,
                             RailShape railShape,
                             CallbackInfoReturnable<Vec3d> ci) {
    // AbstractMinecartEntity parent = ;
    System.out.println(minecart.getChainedParent());
    if (minecart.getChainedParent() != null) {
      ci.setReturnValue(this.getVelocity());
    }
  }
}
