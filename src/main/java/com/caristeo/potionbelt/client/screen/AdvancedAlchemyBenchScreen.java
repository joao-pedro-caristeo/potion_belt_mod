package com.caristeo.potionbelt.client.screen;

import com.caristeo.potionbelt.PotionBeltMod;
import com.caristeo.potionbelt.menu.AdvancedAlchemyBenchMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public final class AdvancedAlchemyBenchScreen extends AbstractContainerScreen<AdvancedAlchemyBenchMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(PotionBeltMod.MOD_ID, "textures/gui/advanced_alchemy_bench.png");
    private static final int GUI_WIDTH = 176;
    private static final int GUI_HEIGHT = 166;
    private static final int SLOT_FRAME_U = 7;
    private static final int SLOT_FRAME_V = 83;

    public AdvancedAlchemyBenchScreen(AdvancedAlchemyBenchMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = GUI_WIDTH;
        imageHeight = GUI_HEIGHT;
        titleLabelX = 8;
        titleLabelY = 6;
        inventoryLabelX = 8;
        inventoryLabelY = 72;
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, titleLabelX, titleLabelY, 0xFF404040, false);
        graphics.drawString(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, 0xFF404040, false);
        for (int i = 0; i < 5; i++) {
            int x = AdvancedAlchemyBenchMenu.POTION_START_X + i * 18;
            String number = Integer.toString(i + 1);
            graphics.drawString(font, number, x + 8 - font.width(number) / 2, 56, 0xFF606060, false);
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);

        // Hide the furnace work area retained in the vanilla base texture.
        graphics.fill(leftPos + 7, topPos + 17, leftPos + 169, topPos + 82, 0xFFC6C6C6);
        drawSlotFrame(graphics, AdvancedAlchemyBenchMenu.BELT_X, AdvancedAlchemyBenchMenu.WORK_SLOT_Y);
        for (int i = 0; i < 5; i++) {
            int x = AdvancedAlchemyBenchMenu.POTION_START_X + i * 18;
            drawSlotFrame(graphics, x, AdvancedAlchemyBenchMenu.WORK_SLOT_Y);
            if (!menu.isBeltSlotEnabled(i)) {
                graphics.fill(leftPos + x, topPos + AdvancedAlchemyBenchMenu.WORK_SLOT_Y,
                        leftPos + x + 16, topPos + AdvancedAlchemyBenchMenu.WORK_SLOT_Y + 16, 0xB05A5A5A);
            }
        }

        // Small vanilla-style transfer arrow.
        int arrowX = leftPos + 55;
        int arrowY = topPos + 41;
        graphics.fill(arrowX, arrowY, arrowX + 14, arrowY + 3, 0xFF8B8B8B);
        graphics.fill(arrowX + 11, arrowY - 3, arrowX + 14, arrowY + 6, 0xFF8B8B8B);
        graphics.fill(arrowX + 14, arrowY - 2, arrowX + 17, arrowY + 5, 0xFF8B8B8B);
        graphics.fill(arrowX + 17, arrowY - 1, arrowX + 20, arrowY + 4, 0xFF8B8B8B);

        if (!menu.getSlot(0).hasItem()) {
            int x = leftPos + AdvancedAlchemyBenchMenu.BELT_X;
            int y = topPos + AdvancedAlchemyBenchMenu.WORK_SLOT_Y;
            graphics.fill(x + 3, y + 6, x + 13, y + 10, 0x55707070);
            graphics.fill(x + 6, y + 4, x + 10, y + 12, 0x55707070);
        }
    }

    private void drawSlotFrame(GuiGraphics graphics, int x, int y) {
        graphics.blit(TEXTURE, leftPos + x - 1, topPos + y - 1,
                SLOT_FRAME_U, SLOT_FRAME_V, 18, 18);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);

        if (isHovering(AdvancedAlchemyBenchMenu.BELT_X, AdvancedAlchemyBenchMenu.WORK_SLOT_Y, 16, 16, mouseX, mouseY)
                && !menu.getSlot(0).hasItem()) {
            graphics.renderTooltip(font, Component.translatable("gui.potionbelt.insert_belt"), mouseX, mouseY);
            return;
        }

        for (int i = 0; i < 5; i++) {
            int x = AdvancedAlchemyBenchMenu.POTION_START_X + i * 18;
            if (!isHovering(x, AdvancedAlchemyBenchMenu.WORK_SLOT_Y, 16, 16, mouseX, mouseY)) continue;
            if (!menu.isBeltSlotEnabled(i)) {
                graphics.renderTooltip(font, Component.translatable("gui.potionbelt.requires_higher_tier"), mouseX, mouseY);
            } else if (!menu.getSlot(i + 1).hasItem()) {
                graphics.renderTooltip(font, Component.translatable("gui.potionbelt.potion_slot", i + 1), mouseX, mouseY);
            }
            return;
        }
    }

}
