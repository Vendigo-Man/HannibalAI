package com.vendigoman.hannibalai.command;

import com.mojang.brigadier.CommandDispatcher;
import com.vendigoman.hannibalai.memory.HannibalWorldData;
import com.vendigoman.hannibalai.memory.PlayerMemory;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;

/**
 * Private dialogue choices and the player's personal memory view.
 */
public final class HannibalCommands {
    private HannibalCommands() {
    }

    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        dispatcher.register(Commands.literal("hannibalai")
                .then(Commands.literal("memory")
                        .executes(context -> showMemory(context.getSource())))
                .then(Commands.literal("reply")
                        .then(Commands.literal("books")
                                .executes(context -> reply(context.getSource(), "books")))
                        .then(Commands.literal("music")
                                .executes(context -> reply(context.getSource(), "music")))
                        .then(Commands.literal("art")
                                .executes(context -> reply(context.getSource(), "art")))
                        .then(Commands.literal("quiet")
                                .executes(context -> reply(context.getSource(), "quiet")))));
    }

    public static void sendDialogueOptions(ServerPlayer player) {
        Component options = Component.empty()
                .append(option("Книги", "books"))
                .append(Component.literal("   "))
                .append(option("Музыка", "music"))
                .append(Component.literal("   "))
                .append(option("Искусство", "art"))
                .append(Component.literal("   "))
                .append(option("Предпочту помолчать", "quiet"));

        player.sendSystemMessage(options);
    }

    private static Component option(String label, String reply) {
        Style style = Style.EMPTY
                .withColor(ChatFormatting.GOLD)
                .withUnderlined(true)
                .withClickEvent(new ClickEvent(
                        ClickEvent.Action.RUN_COMMAND,
                        "/hannibalai reply " + reply
                ));
        return Component.literal("[" + label + "]").setStyle(style);
    }

    private static int reply(CommandSourceStack source, String topic) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        HannibalWorldData worldData = HannibalWorldData.get(player.getServer());
        PlayerMemory memory = worldData.getOrCreate(player.getUUID());

        if (!memory.isDialoguePending()) {
            player.sendSystemMessage(Component.literal(
                    "Сейчас у нас нет незавершённой беседы. Сначала поговорите со мной."
            ).withStyle(ChatFormatting.GRAY));
            return 0;
        }

        // A pending response belongs to the player, not to the entity's current
        // distance. This prevents the conversation becoming stuck if the
        // player steps away or changes dimension before clicking an option.
        memory.completeDialogue();

        if ("quiet".equals(topic)) {
            memory.recordQuietResponse();
            worldData.setDirty();
            player.sendSystemMessage(Component.literal(
                    "Доктор Лектер: Разумеется. Не стану настаивать."
            ).withStyle(ChatFormatting.DARK_RED));
            return 1;
        }

        boolean newTopic = memory.rememberTopic(topic);
        if (newTopic) {
            memory.addRelationship(2);
        }
        worldData.setDirty();

        String response = switch (topic) {
            case "books" -> newTopic
                    ? "Книги порой позволяют понять человека лучше, чем прямые вопросы. Что вы предпочитаете читать?"
                    : "Мы уже говорили о книгах. Я помню, что эта тема вам интересна.";
            case "music" -> newTopic
                    ? "Музыка многое рассказывает о настроении человека. Есть ли произведение, к которому вы возвращаетесь?"
                    : "Вы уже рассказывали мне о своём интересе к музыке. Я не забыл.";
            case "art" -> newTopic
                    ? "Искусство интересно тем, что каждый видит в нём что-то своё. Что вам ближе всего?"
                    : "Мы уже касались темы искусства. Мне запомнился ваш интерес.";
            default -> "Любопытно. Продолжайте.";
        };

        player.sendSystemMessage(Component.literal("Доктор Лектер: " + response)
                .withStyle(ChatFormatting.DARK_RED));
        if (newTopic) {
            player.sendSystemMessage(Component.literal(
                    "Кажется, я начинаю лучше понимать ваши интересы. (+2 доверия)"
            ).withStyle(ChatFormatting.GRAY));
        }

        // The player has answered. A new dialogue is opened only by the next
        // interaction with Hannibal; clicking an old chat option cannot start
        // another conversation.
        return 1;
    }

    private static int showMemory(CommandSourceStack source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        PlayerMemory memory = HannibalWorldData.get(player.getServer()).getOrCreate(player.getUUID());

        int value = memory.getRelationship();
        String relationship;
        if (value <= -25) {
            relationship = "сильное недоверие";
        } else if (value < 0) {
            relationship = "некоторое недоверие";
        } else if (value < 25) {
            relationship = "нейтральное отношение";
        } else {
            relationship = "доверие";
        }

        player.sendSystemMessage(Component.literal("Память Ганнибала о вас")
                .withStyle(ChatFormatting.DARK_RED));
        player.sendSystemMessage(Component.literal("Встреч: " + memory.getMeetings()));
        player.sendSystemMessage(Component.literal(
                "Отношение: " + memory.getRelationship() + " из диапазона -50…+50 (" + relationship + ")"
        ));
        player.sendSystemMessage(Component.literal(
                "Запомненные темы: " + memory.getKnownTopicsDisplay()
        ));
        player.sendSystemMessage(Component.literal(
                "Вы завершали беседу: " + memory.getDeclinedConversations() + " раз."
        ));
        return 1;
    }
}
