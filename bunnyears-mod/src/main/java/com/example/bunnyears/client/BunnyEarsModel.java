package com.example.bunnyears.client;

import com.example.bunnyears.BunnyEars;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

/**
 * Java version of Bunny_Ears.json.
 * Bedrock cubes (origin y=31, size 13) -> Java head-relative y = 24 - (31 + 13) = -20.
 * The texture is 32x32: ear 1 at UV (0,0), ear 2 at UV (12,0).
 */
public class BunnyEarsModel extends HumanoidModel<LivingEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(BunnyEars.MOD_ID, "bunny_ears"), "main");

    public BunnyEarsModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition root = mesh.getRoot();

        // The head part carries the ears, so they follow head movement.
        root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(1.0F, -20.0F, -3.0F, 3.0F, 13.0F, 3.0F)
                        .texOffs(12, 0).addBox(-4.0F, -20.0F, -3.0F, 3.0F, 13.0F, 3.0F),
                PartPose.ZERO);

        // Everything else stays empty (HumanoidModel requires these parts to exist).
        for (String name : new String[]{"hat", "body", "right_arm", "left_arm", "right_leg", "left_leg"}) {
            root.addOrReplaceChild(name, CubeListBuilder.create(), PartPose.ZERO);
        }

        return LayerDefinition.create(mesh, 32, 32);
    }
}
