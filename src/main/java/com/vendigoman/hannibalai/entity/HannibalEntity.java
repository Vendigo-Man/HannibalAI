package com.vendigoman.hannibalai.entity;

import com.vendigoman.hannibalai.command.HannibalCommands;
import com.vendigoman.hannibalai.memory.HannibalWorldData;
import com.vendigoman.hannibalai.memory.PlayerMemory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.ChatFormatting;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * Hannibal's GeckoLib entity implementation.
 *
 * He remains in place instead of wandering away, watches nearby players,
 * and allows only one unfinished dialogue per player.
 */
public class HannibalEntity extends PathfinderMob implements GeoEntity {
    private static final RawAnimation IDLE_ANIMATION =
            RawAnimation.begin().thenLoop("animation.hannibal.idle");
    private static final RawAnimation WALK_ANIMATION =
            RawAnimation.begin().thenLoop("animation.hannibal.walk");

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    public HannibalEntity(EntityType<? extends HannibalEntity> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.FOLLOW_RANGE, 32.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.15D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 16.0F));
        // Hannibal deliberately has no RandomStrollGoal: he should not wander
        // away while the player is trying to talk to him.
        this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "movement", 5, state ->
                state.setAndContinue(state.isMoving() ? WALK_ANIMATION : IDLE_ANIMATION)
        ));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }

        if (!this.level().isClientSide && player instanceof ServerPlayer serverPlayer
                && this.level() instanceof ServerLevel serverLevel) {
            // Stop any residual pathing before beginning or resuming a conversation.
            this.getNavigation().stop();

            HannibalWorldData worldData = HannibalWorldData.get(serverLevel.getServer());
            PlayerMemory memory = worldData.getOrCreate(serverPlayer.getUUID());

            if (memory.isDialoguePending()) {
                serverPlayer.sendSystemMessage(Component.literal(
                        "Мы ещё не обсудили предыдущую тему. Я всё ещё жду вашего ответа."
                ).withStyle(ChatFormatting.DARK_RED));
                HannibalCommands.sendDialogueOptions(serverPlayer);
                return InteractionResult.CONSUME;
            }

            boolean firstMeeting = memory.getMeetings() == 0;
            long gameTime = serverLevel.getGameTime();

            if (firstMeeting) {
                serverPlayer.sendSystemMessage(Component.literal(
                        "Добрый вечер. Доктор Ганнибал Лектер. Я психотерапевт и сотрудничаю с ФБР."
                ).withStyle(ChatFormatting.DARK_RED));
            } else if ("quiet".equals(memory.getLastResponse())) {
                serverPlayer.sendSystemMessage(Component.literal(
                        "В прошлый раз вы предпочли не продолжать беседу. Я помню и не стану настаивать."
                ));
            } else if (!memory.getLastTopic().isEmpty()) {
                serverPlayer.sendSystemMessage(Component.literal(
                        "Рад снова вас видеть. Я помню, что мы говорили о " +
                                memory.getLastTopicDisplay() + ". Хотите продолжить?"
                ));
            } else {
                serverPlayer.sendSystemMessage(Component.literal(
                        "Рад новой встрече. Как вы поживаете?"
                ));
            }

            memory.recordMeeting(gameTime);
            memory.beginDialogue();
            worldData.setDirty();

            serverPlayer.sendSystemMessage(Component.literal(
                    "Что вам было бы интересно обсудить?"
            ).withStyle(ChatFormatting.GRAY));
            HannibalCommands.sendDialogueOptions(serverPlayer);
        }

        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    @Override
    public boolean isPersistenceRequired() {
        return true;
    }
}
