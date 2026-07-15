package com.caristeo.potionbelt.client;

import com.caristeo.potionbelt.belt.BeltFinder;
import com.caristeo.potionbelt.belt.BeltStorage;
import com.caristeo.potionbelt.config.ClientConfig;
import com.caristeo.potionbelt.item.AbstractPotionBeltItem;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class PotionBeltHud {
    private static final int SLOT_SIZE = 18;
    private static final int HOTBAR_HALF_WIDTH = 91;
    private static final int HUD_BOTTOM_MARGIN = 54;
    private static final float LABEL_SCALE = 0.6F;

    private PotionBeltHud() {}

    public static void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!ClientConfig.SHOW_HUD.get() || minecraft.options.hideGui || minecraft.player == null) return;

        ItemStack belt = BeltFinder.equipped(minecraft.player).orElse(ItemStack.EMPTY);
        if (!(belt.getItem() instanceof AbstractPotionBeltItem beltItem)) return;

        // Keep the overlay no larger than a vanilla slot. Values below 1 still allow a
        // deliberately smaller HUD, while old configs above 1 can no longer obscure the view.
        float scale = Math.min(1.0F, ClientConfig.HUD_SCALE.get().floatValue());
        int capacity = beltItem.tier().capacity();
        float centerX = graphics.guiWidth() / 2.0F;
        float physicalX = centerX - HOTBAR_HALF_WIDTH;
        float physicalY = graphics.guiHeight() - HUD_BOTTOM_MARGIN - SLOT_SIZE * scale;

        graphics.pose().pushPose();
        graphics.pose().scale(scale, scale, 1.0F);
        int startX = Math.round(physicalX / scale);
        int y = Math.round(physicalY / scale);

        for (int i = 0; i < capacity; i++) {
            ItemStack potion = BeltStorage.get(belt, i);
            if (potion.isEmpty() && !ClientConfig.SHOW_EMPTY.get()) continue;
            int x = startX + i * SLOT_SIZE;
            renderSlot(graphics, minecraft, potion, x, y, i);
        }
        renderCooldownBar(graphics, minecraft, belt, startX, y + SLOT_SIZE + 1,
                capacity * SLOT_SIZE, deltaTracker.getGameTimeDeltaPartialTick(false));
        graphics.pose().popPose();
    }

    private static void renderCooldownBar(GuiGraphics graphics, Minecraft minecraft, ItemStack belt,
                                          int x, int y, int width, float partialTick) {
        float remaining = minecraft.player.getCooldowns().getCooldownPercent(belt.getItem(), partialTick);
        if (remaining <= 0.0F) return;

        int fillWidth = Math.max(1, Math.round(width * remaining));
        graphics.fill(x, y, x + width, y + 2, 0xD9000000);
        graphics.fill(x, y, x + fillWidth, y + 1, 0xFFE0E0E0);
    }

    private static void renderSlot(GuiGraphics graphics, Minecraft minecraft, ItemStack potion, int x, int y, int index) {
        graphics.fill(x, y, x + SLOT_SIZE, y + SLOT_SIZE, 0xD9000000);
        graphics.fill(x + 1, y + 1, x + SLOT_SIZE - 1, y + SLOT_SIZE - 1, 0xD98B8B8B);
        graphics.fill(x + 2, y + 2, x + SLOT_SIZE - 1, y + SLOT_SIZE - 1,
                potion.isEmpty() ? 0xD92A2A2A : 0xD93A3A3A);

        if (!potion.isEmpty()) {
            graphics.renderItem(potion, x + 1, y + 1);
            if (potion.getCount() > 1) {
                drawSmallLabel(graphics, minecraft, Component.literal(Integer.toString(potion.getCount())),
                        x + SLOT_SIZE - 1, y + SLOT_SIZE - 7, 0xFFFFFFFF);
            }
        }

        if (ClientConfig.SHOW_KEYS.get()) {
            Component key = ModKeyMappings.USE_SLOT[index].getTranslatedKeyMessage();
            drawSmallLabel(graphics, minecraft, key, x + SLOT_SIZE - 1, y + 1,
                    potion.isEmpty() ? 0xFF8A8A8A : 0xFFD8D8D8);
        }
    }

    private static void drawSmallLabel(GuiGraphics graphics, Minecraft minecraft, Component text,
                                       int rightX, int y, int color) {
        graphics.pose().pushPose();
        graphics.pose().translate(rightX, y, 200.0F);
        graphics.pose().scale(LABEL_SCALE, LABEL_SCALE, 1.0F);
        graphics.drawString(minecraft.font, text, -minecraft.font.width(text), 0, color, false);
        graphics.pose().popPose();
    }
}
