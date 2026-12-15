package tfar.unstabletools.item.tools;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

public class UnstableBowItem extends BowItem {

  public UnstableBowItem(Properties pProperties) {
    super(pProperties);
  }

  @Override
  public void releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeLeft) {
    if (entityLiving instanceof Player player) {
      ItemStack itemstack = player.getProjectile(stack);
      if (!itemstack.isEmpty()) {
        int charge = this.getUseDuration(stack, entityLiving) - timeLeft;
        float power = getOverchargedPowerForTime(charge);
        if (power >= 0.1F) {
          List<ItemStack> projectiles = draw(stack, itemstack, player);
          if (level instanceof ServerLevel serverLevel && !projectiles.isEmpty()) {
            this.shoot(serverLevel, player, player.getUsedItemHand(), stack, projectiles, power * 3.0F, 1.0F, power >= 1.0F, null);
          }

          level.playSound(
              null,
              player.getX(),
              player.getY(),
              player.getZ(),
              SoundEvents.ARROW_SHOOT,
              SoundSource.PLAYERS,
              1.0F,
              1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + power * 0.5F
          );
          player.awardStat(Stats.ITEM_USED.get(this));
        }
      }
    }
  }

  public static float getOverchargedPowerForTime(int charge) {
    float f = (float) charge / 20.0F;
    f = (f * f + f * 2.0F) / 3.0F;
    if (f > 3.0F) {
      f = 3.0F;
    }
    return f;
  }

  @Override
  public boolean isEnchantable(ItemStack pStack) {
    return true;
  }

}
