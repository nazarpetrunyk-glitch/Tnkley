package ua.tinekryl;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

public class TinekrylEntity extends TamableAnimal {
    /** 2 хвилини у тіках: стільки росте малюк. */
    public static final int GROW_TICKS = 2 * 60 * 20;

    private static final EntityDataAccessor<Boolean> SADDLED =
            SynchedEntityData.defineId(TinekrylEntity.class, EntityDataSerializers.BOOLEAN);

    public TinekrylEntity(EntityType<? extends TinekrylEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 60.0)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.ATTACK_DAMAGE, 6.0)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.SCALE, 1.6); // дорослий більший; малюк вдвічі менший
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new FollowOwnerGoal(this, 1.1, 8.0F, 3.0F));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SADDLED, false);
    }

    public boolean isSaddled() {
        return entityData.get(SADDLED);
    }

    public void setSaddled(boolean saddled) {
        entityData.set(SADDLED, saddled);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.putBoolean("Saddled", isSaddled());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        setSaddled(in.getBooleanOr("Saddled", false));
    }

    /** Будь-яка риба, крім фугу (іглобрюха). */
    public static boolean isAllowedFish(ItemStack stack) {
        return stack.is(ItemTags.FISHES) && !stack.is(Items.PUFFERFISH);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return isAllowedFish(stack);
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return null; // розмноження лише через яйце
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (isAllowedFish(stack)) {
            if (level().isClientSide()) {
                return InteractionResult.SUCCESS;
            }
            if (!isTame()) {
                tame(player);
                level().broadcastEntityEvent(this, (byte) 7);
            }
            if (isBaby()) {
                ageUp(AgeableMob.getSpeedUpSecondsWhenFeeding(-getAge()));
            }
            heal(4.0F);
            stack.shrink(player.hasInfiniteMaterials() ? 0 : 1);
            playSound(SoundEvents.GENERIC_EAT.value(), 1.0F, 1.0F);
            return InteractionResult.SUCCESS;
        }

        if (isTame() && isOwnedBy(player) && !isBaby()) {
            if (!isSaddled() && stack.is(Items.SADDLE)) {
                if (!level().isClientSide()) {
                    setSaddled(true);
                    stack.shrink(player.hasInfiniteMaterials() ? 0 : 1);
                    level().playSound(null, blockPosition(), SoundEvents.HORSE_SADDLE.value(),
                            SoundSource.NEUTRAL, 1.0F, 1.0F);
                }
                return InteractionResult.SUCCESS;
            }
            if (isSaddled() && !player.isSecondaryUseActive()) {
                if (!level().isClientSide()) {
                    player.startRiding(this);
                }
                return InteractionResult.SUCCESS;
            }
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public LivingEntity getControllingPassenger() {
        if (isSaddled() && getFirstPassenger() instanceof Player player) {
            return player;
        }
        return null;
    }

    @Override
    public boolean isNoGravity() {
        return super.isNoGravity() || getControllingPassenger() != null;
    }

    @Override
    public void travel(Vec3 input) {
        if (!(getControllingPassenger() instanceof Player rider) || !isAlive()) {
            super.travel(input);
            return;
        }

        // Дракон дивиться туди ж, куди й гравець
        setYRot(rider.getYRot());
        yRotO = getYRot();
        setXRot(rider.getXRot() * 0.5F);
        setRot(getYRot(), getXRot());
        yBodyRot = getYRot();
        yHeadRot = getYRot();

        if (isLocalInstanceAuthoritative()) {
            Vec3 look = rider.getLookAngle();
            Vec3 left = new Vec3(look.z, 0.0, -look.x).normalize();
            // Спринт (Ctrl) дає прискорення; без W дракон плавно зависає
            double accel = rider.isSprinting() ? 0.26 : 0.14;
            Vec3 velocity = getDeltaMovement().scale(0.86)
                    .add(look.scale(rider.zza * accel))
                    .add(left.scale(rider.xxa * 0.08));
            setDeltaMovement(velocity);
            move(MoverType.SELF, velocity);
            resetFallDistance();
        }
    }
}
