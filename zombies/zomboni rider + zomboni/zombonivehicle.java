// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class zombonivehicle<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "zombonivehicle"), "main");
	private final ModelPart root;
	private final ModelPart vehicle;
	private final ModelPart steering;
	private final ModelPart shit;
	private final ModelPart broom;
	private final ModelPart wheel_front;
	private final ModelPart wheel_back;
	private final ModelPart seat;
	private final ModelPart jockey;
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart right_arm;
	private final ModelPart left_arm;
	private final ModelPart right_leg;
	private final ModelPart left_leg;

	public zombonivehicle(ModelPart root) {
		this.root = root.getChild("root");
		this.vehicle = this.root.getChild("vehicle");
		this.steering = this.vehicle.getChild("steering");
		this.shit = this.vehicle.getChild("shit");
		this.broom = this.vehicle.getChild("broom");
		this.wheel_front = this.vehicle.getChild("wheel_front");
		this.wheel_back = this.vehicle.getChild("wheel_back");
		this.seat = this.vehicle.getChild("seat");
		this.jockey = this.root.getChild("jockey");
		this.head = this.jockey.getChild("head");
		this.body = this.jockey.getChild("body");
		this.right_arm = this.jockey.getChild("right_arm");
		this.left_arm = this.jockey.getChild("left_arm");
		this.right_leg = this.jockey.getChild("right_leg");
		this.left_leg = this.jockey.getChild("left_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition vehicle = root.addOrReplaceChild("vehicle", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -20.0F, -24.0F, 16.0F, 16.0F, 24.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(-8.0F, -20.5F, -24.25F, 16.0F, 4.0F, 24.0F, new CubeDeformation(0.75F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone_r1 = vehicle.addOrReplaceChild("bone_r1", CubeListBuilder.create().texOffs(0, 68).addBox(-8.0F, 0.0F, -24.0F, 16.0F, 4.0F, 24.0F, new CubeDeformation(0.5F)), PartPose.offsetAndRotation(0.0F, -24.0F, -0.6F, 0.1309F, 0.0F, 0.0F));

		PartDefinition steering = vehicle.addOrReplaceChild("steering", CubeListBuilder.create(), PartPose.offset(0.1F, -19.1F, 1.6F));

		PartDefinition cube_r1 = steering.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 78).addBox(-1.0F, -3.5F, -3.5F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, -3.1416F));

		PartDefinition shit = vehicle.addOrReplaceChild("shit", CubeListBuilder.create().texOffs(51, 58).addBox(-8.0F, 2.0F, -3.0F, 16.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(16, 27).addBox(-6.0F, 0.0F, -2.0F, 12.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, 6.0F));

		PartDefinition broom = vehicle.addOrReplaceChild("broom", CubeListBuilder.create().texOffs(17, 28).addBox(-6.0F, 0.0F, -1.5F, 12.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(14, 61).addBox(-8.0F, 2.0F, -2.5F, 16.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(57, 0).addBox(-9.0F, -11.75F, -0.5F, 18.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, -12.5F));

		PartDefinition wheel_front = vehicle.addOrReplaceChild("wheel_front", CubeListBuilder.create().texOffs(20, 0).addBox(8.0F, -3.5F, -3.5F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(13, 94).addBox(-8.0F, -0.5F, -0.5F, 16.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.5F, -19.5F));

		PartDefinition cube_r2 = wheel_front.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -3.0F, -3.0F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, -0.5F, 0.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition wheel_back = vehicle.addOrReplaceChild("wheel_back", CubeListBuilder.create().texOffs(0, 0).addBox(8.0F, -3.5F, -3.5F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(13, 94).addBox(-8.0F, -0.5F, -0.5F, 16.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.5F, -4.5F));

		PartDefinition cube_r3 = wheel_back.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -3.0F, -4.0F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, -0.5F, -0.5F, 0.0F, 3.1416F, 0.0F));

		PartDefinition seat = vehicle.addOrReplaceChild("seat", CubeListBuilder.create().texOffs(3, 45).addBox(-8.0F, -16.0F, 4.0F, 16.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(43, 41).addBox(-8.0F, -8.0F, 0.0F, 16.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(20, 26).addBox(-4.0F, -8.0F, 8.0F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone_r2 = seat.addOrReplaceChild("bone_r2", CubeListBuilder.create().texOffs(56, 82).addBox(-8.0F, -8.0F, -2.0F, 16.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0F, 12.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition jockey = root.addOrReplaceChild("jockey", CubeListBuilder.create(), PartPose.offset(0.0F, -8.0F, 2.0F));

		PartDefinition head = jockey.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(32, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5F)), PartPose.offset(0.0F, -20.0F, 4.0F));

		PartDefinition body = jockey.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(14, 30).addBox(-4.0F, -1.0F, -3.0F, 8.0F, 14.0F, 6.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, -20.0F, 4.0F));

		PartDefinition right_arm = jockey.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 16).addBox(-4.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(40, 32).addBox(-4.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(-4.0F, -18.0F, 4.0F, -1.0472F, 0.0F, 0.0F));

		PartDefinition left_arm = jockey.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 48).addBox(0.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(48, 48).addBox(0.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(4.0F, -18.0F, 4.0F, -1.0472F, 0.0F, 0.0F));

		PartDefinition right_leg = jockey.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 32).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(-2.0F, -12.0F, 0.0F));

		PartDefinition left_leg = jockey.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(16, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(2.0F, -12.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 96, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}