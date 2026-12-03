// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class Dolphin_Zombie_Baby<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "dolphin_zombie_baby"), "main");
	private final ModelPart body2;
	private final ModelPart head2;
	private final ModelPart nose2;
	private final ModelPart tail2;
	private final ModelPart tail_fin2;
	private final ModelPart back_fin2;
	private final ModelPart left_fin2;
	private final ModelPart right_fin2;

	public Dolphin_Zombie_Baby(ModelPart root) {
		this.body2 = root.getChild("body2");
		this.head2 = this.body2.getChild("head2");
		this.nose2 = this.head2.getChild("nose2");
		this.tail2 = this.body2.getChild("tail2");
		this.tail_fin2 = this.tail2.getChild("tail_fin2");
		this.back_fin2 = this.body2.getChild("back_fin2");
		this.left_fin2 = this.body2.getChild("left_fin2");
		this.right_fin2 = this.body2.getChild("right_fin2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body2 = partdefinition.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(20, 0).addBox(-2.0F, -5.0F, -1.0F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 24.0F, -3.0F));

		PartDefinition head2 = body2.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -3.5F, -4.0F, 6.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -1.5F, -1.0F));

		PartDefinition nose2 = head2.addOrReplaceChild("nose2", CubeListBuilder.create().texOffs(0, 9).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, -4.0F));

		PartDefinition tail2 = body2.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 13).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -1.5F, 7.0F));

		PartDefinition tail_fin2 = tail2.addOrReplaceChild("tail_fin2", CubeListBuilder.create().texOffs(22, 13).addBox(-4.0F, -0.5F, -1.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 6.0F));

		PartDefinition back_fin2 = body2.addOrReplaceChild("back_fin2", CubeListBuilder.create().texOffs(42, 0).addBox(-0.5F, -1.0F, 1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -3.5F, 0.3F, 0.8727F, 0.0F, 0.0F));

		PartDefinition left_fin2 = body2.addOrReplaceChild("left_fin2", CubeListBuilder.create().texOffs(34, 18).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8F, -1.65F, 0.4F, 0.8727F, 0.0F, 1.7017F));

		PartDefinition right_fin2 = body2.addOrReplaceChild("right_fin2", CubeListBuilder.create().texOffs(48, 18).mirror().addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8F, -1.65F, 0.4F, 0.8727F, 0.0F, -1.7017F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}