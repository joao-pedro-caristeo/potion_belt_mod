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
    public AdvancedAlchemyBenchScreen(AdvancedAlchemyBenchMenu menu, Inventory inventory, Component title) { super(menu, inventory, title); imageHeight = 166; inventoryLabelY = 72; }
    @Override protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);
        for (int i = 0; i < 5; i++) graphics.drawString(font, Integer.toString(i + 1), leftPos + 68 + i * 18, topPos + 24, 0xFFB0B0B0, false);
    }
    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) { super.render(graphics, mouseX, mouseY, partialTick); renderTooltip(graphics, mouseX, mouseY); }
}
