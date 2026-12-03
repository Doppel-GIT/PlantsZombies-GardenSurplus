// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class Rotobaga extends EntityModel<Entity> {
	private final ModelPart Body;
	private final ModelPart head;
	private final ModelPart roots;
	private final ModelPart spouts;
	private final ModelPart leaves;
	public Rotobaga(ModelPart root) {
		this.Body = root.getChild("Body");
		this.head = this.Body.getChild("head");
		this.roots = this.head.getChild("roots");
		this.spouts = this.Body.getChild("spouts");
		this.leaves = this.Body.getChild("leaves");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData Body = modelPartData.addChild("Body", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 18.0F, 0.0F));

		ModelPartData head = Body.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-6.0F, -8.5F, -6.5F, 12.0F, 9.0F, 12.0F, new Dilation(-1.33F))
		.uv(5, 21).cuboid(-3.5F, -9.0F, -4.0F, 7.0F, 2.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.5F));

		ModelPartData cube_r1 = head.addChild("cube_r1", ModelPartBuilder.create().uv(7, 30).cuboid(-2.5F, -1.0F, -2.5F, 5.0F, 1.0F, 5.0F, new Dilation(0.0F))
		.uv(36, 0).cuboid(-1.5F, -10.1F, -1.5F, 3.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.1F, -0.5F, 0.0F, -0.7854F, 0.0F));

		ModelPartData roots = head.addChild("roots", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -1.0F, -0.5F));

		ModelPartData root_r1 = roots.addChild("root_r1", ModelPartBuilder.create().uv(54, 7).cuboid(0.0F, -2.0F, -2.5F, 0.0F, 4.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 3.0F, 0.0F, 0.0F, -2.3562F, 0.0F));

		ModelPartData root_r2 = roots.addChild("root_r2", ModelPartBuilder.create().uv(54, -5).cuboid(0.0F, -2.0F, -2.5F, 0.0F, 4.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 3.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		ModelPartData spouts = Body.addChild("spouts", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -1.2F, 0.0F));

		ModelPartData cube_r2 = spouts.addChild("cube_r2", ModelPartBuilder.create().uv(36, 24).cuboid(-1.4F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new Dilation(-0.33F)), ModelTransform.of(-4.1F, -0.5F, 4.0F, -2.8798F, 0.7854F, 3.1416F));

		ModelPartData cube_r3 = spouts.addChild("cube_r3", ModelPartBuilder.create().uv(36, 24).cuboid(-1.4F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new Dilation(-0.33F)), ModelTransform.of(3.9F, -0.5F, 4.0F, -2.8798F, -0.7854F, 3.1416F));

		ModelPartData cube_r4 = spouts.addChild("cube_r4", ModelPartBuilder.create().uv(36, 24).cuboid(-1.4F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new Dilation(-0.33F)), ModelTransform.of(-4.1F, -0.5F, -4.0F, 0.2618F, 0.7854F, 0.0F));

		ModelPartData cube_r5 = spouts.addChild("cube_r5", ModelPartBuilder.create().uv(36, 24).cuboid(-1.4F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, new Dilation(-0.33F)), ModelTransform.of(3.9F, -0.5F, -4.0F, 0.2618F, -0.7854F, 0.0F));

		ModelPartData leaves = Body.addChild("leaves", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -10.25F, 0.0F));

		ModelPartData cube_r6 = leaves.addChild("cube_r6", ModelPartBuilder.create().uv(29, 5).cuboid(-3.0F, 0.0F, -6.0F, 6.0F, 0.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 1.0F, 3.0543F, 0.0F, 3.1416F));

		ModelPartData cube_r7 = leaves.addChild("cube_r7", ModelPartBuilder.create().uv(29, 5).cuboid(-3.0F, 0.0F, -6.0F, 6.0F, 0.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, -1.0F, -0.0873F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		Body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}