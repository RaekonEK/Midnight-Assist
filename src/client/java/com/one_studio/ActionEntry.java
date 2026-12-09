package com.one_studio;

import me.shedaniel.clothconfig2.api.AbstractConfigListEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Optional;

public class ActionEntry extends AbstractConfigListEntry<Void> {
    private final Runnable action;
    private final ItemStack icon;

    private int lastX;
    private int lastY;
    private int lastWidth;
    private int lastHeight;

    public ActionEntry(Component name, Runnable action) {
        this(name, ItemStack.EMPTY, action);
    }

    public ActionEntry(Component name, ItemStack icon, Runnable action) {
        super(name, false);
        this.icon = icon;
        this.action = action;
    }

    @Override
    public Void getValue() {
        return null;
    }

    @Override
    public Optional<Void> getDefaultValue() {
        return Optional.empty();
    }

    @Override
    public int getItemHeight() {
        return 24;
    }

    @Override
    public List<? extends NarratableEntry> narratables() {
        return List.of();
    }

    @Override
    public List<? extends GuiEventListener> children() {
        return List.of();
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor extractor, int index, int y, int x, int entryWidth, int entryHeight, boolean isHovered) {
        this.lastX = x;
        this.lastY = y;
        this.lastWidth = entryWidth;
        this.lastHeight = entryHeight;

        int mouseX = extractor.mouseX();
        int mouseY = extractor.mouseY();
        boolean hover = mouseX >= x && mouseX < x + entryWidth && mouseY >= y && mouseY < y + entryHeight;
        if (hover) {
            extractor.fill(x + 1, y + 1, x + entryWidth - 1, y + entryHeight - 1, 0x33FFFFFF);
        }

        if (!icon.isEmpty()) {
            extractor.fakeItem(icon, x + 4, y + (entryHeight - 16) / 2);
        }

        Font font = Minecraft.getInstance().font;
        extractor.centeredText(font, getFieldName(), x + entryWidth / 2, y + (entryHeight - 8) / 2, hover ? 0xFFFFFFA0 : 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 1
                && event.x() >= lastX && event.x() < lastX + lastWidth
                && event.y() >= lastY && event.y() < lastY + lastHeight) {
            action.run();
            return true;
        }
        return false;
    }
}
