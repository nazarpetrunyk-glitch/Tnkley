package ua.tinekryl.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;
import ua.tinekryl.TinekrylMod;

public class TinekrylModel extends EntityModel<TinekrylRenderState> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(TinekrylMod.MOD_ID, "tinekryl"), "main");

    private static final float DEG = (float) Math.PI / 180F;

    private final ModelPart body, neck1, neck2, head;
    private final ModelPart tail1, tail2, tail3, fin;
    private final ModelPart wingLArm, wingLFore, wingRArm, wingRFore;
    private final ModelPart legFL, legFR, legBL, legBR;

    public TinekrylModel(ModelPart root) {
        super(root);
        body = root.getChild("body");
        neck1 = body.getChild("neck1");
        neck2 = neck1.getChild("neck2");
        head = neck2.getChild("head");
        tail1 = body.getChild("tail1");
        tail2 = tail1.getChild("tail2");
        tail3 = tail2.getChild("tail3");
        fin = tail3.getChild("fin");
        wingLArm = body.getChild("wing_l_arm");
        wingLFore = wingLArm.getChild("wing_l_fore");
        wingRArm = body.getChild("wing_r_arm");
        wingRFore = wingRArm.getChild("wing_r_fore");
        legFL = body.getChild("leg_fl");
        legFR = body.getChild("leg_fr");
        legBL = body.getChild("leg_bl");
        legBR = body.getChild("leg_br");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -8.0F, 8.0F, 8.0F, 16.0F),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition neck1 = body.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(48, 24).addBox(-2.5F, -2.5F, -5.0F, 5.0F, 5.0F, 5.0F),
                PartPose.offset(0.0F, -1.0F, -7.0F));
        PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(100, 24).addBox(-2.0F, -2.0F, -5.0F, 4.0F, 4.0F, 5.0F),
                PartPose.offset(0.0F, 0.0F, -5.0F));
        PartDefinition head = neck2.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 24).addBox(-3.0F, -2.5F, -6.0F, 6.0F, 5.0F, 6.0F).texOffs(54, 35).addBox(-2.0F, -1.0F, -10.0F, 4.0F, 3.0F, 4.0F),
                PartPose.offset(0.0F, 0.0F, -5.0F));
        PartDefinition horn_l = head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(70, 35).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 5.0F),
                PartPose.offset(2.0F, -2.0F, -1.0F));
        PartDefinition horn_r = head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(70, 35).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 5.0F),
                PartPose.offset(-2.0F, -2.0F, -1.0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(24, 24).addBox(-3.0F, -2.5F, 0.0F, 6.0F, 5.0F, 6.0F),
                PartPose.offset(0.0F, 0.0F, 7.5F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(68, 24).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 6.0F),
                PartPose.offset(0.0F, 0.0F, 6.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(0, 35).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 6.0F),
                PartPose.offset(0.0F, 0.0F, 6.0F));
        PartDefinition fin = tail3.addOrReplaceChild("fin", CubeListBuilder.create().texOffs(82, 35).addBox(-4.0F, -0.5F, 0.0F, 8.0F, 1.0F, 5.0F),
                PartPose.offset(0.0F, 0.0F, 6.0F));
        PartDefinition spike0 = body.addOrReplaceChild("spike0", CubeListBuilder.create().texOffs(50, 44).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, -4.0F, -4.0F));
        PartDefinition spike1 = body.addOrReplaceChild("spike1", CubeListBuilder.create().texOffs(50, 44).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, -4.0F, 0.0F));
        PartDefinition spike2 = body.addOrReplaceChild("spike2", CubeListBuilder.create().texOffs(50, 44).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, -4.0F, 4.0F));
        PartDefinition wing_l_arm = body.addOrReplaceChild("wing_l_arm", CubeListBuilder.create().texOffs(0, 44).addBox(0.0F, -1.0F, -1.5F, 10.0F, 2.0F, 3.0F),
                PartPose.offset(3.5F, -3.5F, -3.0F));
        PartDefinition wing_l_mem = wing_l_arm.addOrReplaceChild("wing_l_mem", CubeListBuilder.create().texOffs(48, 0).addBox(0.0F, 0.0F, 0.0F, 10.0F, 1.0F, 11.0F),
                PartPose.offset(0.0F, 0.5F, 1.0F));
        PartDefinition wing_l_fore = wing_l_arm.addOrReplaceChild("wing_l_fore", CubeListBuilder.create().texOffs(26, 44).addBox(0.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F),
                PartPose.offset(10.0F, 0.0F, 0.0F));
        PartDefinition wing_l_fmem = wing_l_fore.addOrReplaceChild("wing_l_fmem", CubeListBuilder.create().texOffs(18, 35).addBox(0.0F, 0.0F, 0.0F, 10.0F, 1.0F, 8.0F),
                PartPose.offset(0.0F, 0.5F, 1.0F));
        PartDefinition wing_r_arm = body.addOrReplaceChild("wing_r_arm", CubeListBuilder.create().texOffs(0, 44).addBox(-10.0F, -1.0F, -1.5F, 10.0F, 2.0F, 3.0F),
                PartPose.offset(-3.5F, -3.5F, -3.0F));
        PartDefinition wing_r_mem = wing_r_arm.addOrReplaceChild("wing_r_mem", CubeListBuilder.create().texOffs(48, 0).addBox(-10.0F, 0.0F, 0.0F, 10.0F, 1.0F, 11.0F),
                PartPose.offset(0.0F, 0.5F, 1.0F));
        PartDefinition wing_r_fore = wing_r_arm.addOrReplaceChild("wing_r_fore", CubeListBuilder.create().texOffs(26, 44).addBox(-10.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F),
                PartPose.offset(-10.0F, 0.0F, 0.0F));
        PartDefinition wing_r_fmem = wing_r_fore.addOrReplaceChild("wing_r_fmem", CubeListBuilder.create().texOffs(18, 35).addBox(-10.0F, 0.0F, 0.0F, 10.0F, 1.0F, 8.0F),
                PartPose.offset(0.0F, 0.5F, 1.0F));
        PartDefinition leg_fl = body.addOrReplaceChild("leg_fl", CubeListBuilder.create().texOffs(88, 24).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F),
                PartPose.offset(3.5F, 3.0F, -5.0F));
        PartDefinition leg_fr = body.addOrReplaceChild("leg_fr", CubeListBuilder.create().texOffs(88, 24).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 7.0F, 3.0F),
                PartPose.offset(-3.5F, 3.0F, -5.0F));
        PartDefinition leg_bl = body.addOrReplaceChild("leg_bl", CubeListBuilder.create().texOffs(90, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F),
                PartPose.offset(3.5F, 2.0F, 5.0F));
        PartDefinition leg_br = body.addOrReplaceChild("leg_br", CubeListBuilder.create().texOffs(90, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F),
                PartPose.offset(-3.5F, 2.0F, 5.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(TinekrylRenderState s) {
        super.setupAnim(s);
        float t = s.ageInTicks;

        // Тіло: нахил у польоті за напрямком і крен на поворотах
        body.xRot = s.flying ? s.pitch * DEG * 0.7F : 0.0F;
        body.zRot = s.flying ? s.roll : 0.0F;

        // Шия і голова
        neck1.xRot = -0.45F;
        neck2.xRot = 0.5F;
        neck1.yRot = s.yRot * DEG * 0.25F;
        neck2.yRot = s.yRot * DEG * 0.25F;
        head.yRot = s.yRot * DEG * 0.5F;
        head.xRot = s.xRot * DEG * 0.8F - 0.05F;

        // Хвіст хвилею
        float sway = t * 0.12F;
        tail1.xRot = s.flying ? -0.1F : 0.05F;
        tail1.yRot = (float) Math.sin(sway) * 0.12F;
        tail2.yRot = (float) Math.sin(sway - 0.7F) * 0.18F;
        tail3.yRot = (float) Math.sin(sway - 1.4F) * 0.22F;
        fin.yRot = (float) Math.sin(sway - 2.1F) * 0.2F;

        // Крила
        if (s.flying) {
            float f = t * 0.4F;
            float up = (float) Math.sin(f);
            float lag = (float) Math.sin(f - 0.9F);
            wingLArm.zRot = -0.15F - up * 0.75F;
            wingLFore.zRot = -lag * 0.55F;
            wingRArm.zRot = 0.15F + up * 0.75F;
            wingRFore.zRot = lag * 0.55F;
        } else {
            wingLArm.zRot = 0.5F;
            wingLFore.zRot = 0.9F;
            wingRArm.zRot = -0.5F;
            wingRFore.zRot = -0.9F;
        }

        // Лапи
        if (s.flying) {
            legFL.xRot = -0.7F;
            legFR.xRot = -0.7F;
            legBL.xRot = 0.9F;
            legBR.xRot = 0.9F;
        } else {
            float pos = s.walkAnimationPos * 0.6662F;
            float amp = 1.2F * s.walkAnimationSpeed;
            legFL.xRot = (float) Math.cos(pos) * amp;
            legBR.xRot = (float) Math.cos(pos) * amp;
            legFR.xRot = (float) Math.cos(pos + Math.PI) * amp;
            legBL.xRot = (float) Math.cos(pos + Math.PI) * amp;
        }
    }
}
