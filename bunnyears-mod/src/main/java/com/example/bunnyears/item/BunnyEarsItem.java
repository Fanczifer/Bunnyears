package com.example.bunnyears.item;

import com.example.bunnyears.BunnyEars;
import com.example.bunnyears.client.BunnyEarsModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

/** Bunny ears: an armor item that only fits the helmet slot and never takes damage. */
public class BunnyEarsItem extends ArmorItem {

    public BunnyEarsItem(Properties properties) {
        super(BunnyEarsMaterial.INSTANCE, ArmorItem.Type.HELMET, properties);
    }

    /** Infinite durability. */
    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }

    @Override
    public @Nullable String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return BunnyEars.MOD_ID + ":textures/models/armor/bunny_ears.png";
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private BunnyEarsModel model;

            @Override
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack,
                                                          EquipmentSlot slot, HumanoidModel<?> original) {
                if (model == null) {
                    model = new BunnyEarsModel(
                            Minecraft.getInstance().getEntityModels().bakeLayer(BunnyEarsModel.LAYER_LOCATION));
                }
                return model;
            }
        });
    }
}
