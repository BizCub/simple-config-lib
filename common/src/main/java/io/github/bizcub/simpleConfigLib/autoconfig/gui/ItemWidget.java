package io.github.bizcub.simpleConfigLib.autoconfig.gui;

import io.github.bizcub.simpleConfigLib.internal.GuiSounds;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import io.github.bizcub.simpleConfigLib.autoconfig.selector.*;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.ItemSelector;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.StringSelector;

import java.lang.reflect.Field;
import java.util.function.Consumer;

final class ItemWidget extends AbstractWidget {
    private final Font font;
    private final StringSelectorProvider provider;
    private final Consumer<String> onChange;
    private final Consumer<ItemWidget> open;
    private String value;
    private SelectorEntry entry;

    ItemWidget(Font font, String value, StringSelectorProvider provider, Consumer<String> onChange, Consumer<ItemWidget> open) {
        super(0, 0, 150, 20, Component.empty());
        this.font = font;
        this.provider = provider;
        this.onChange = onChange;
        this.open = open;
        update(value);
    }

    String value() { return this.value; }

    StringSelectorProvider provider() { return this.provider; }

    SelectorEntry entry() { return this.entry; }

    @SuppressWarnings("deprecation")
    static StringSelectorProvider providerFor(Field field) {
        StringSelector selector = field.getAnnotation(StringSelector.class);
        if (selector != null) {
            try {
                return selector.value().getConstructor().newInstance();
            } catch (ReflectiveOperationException e) {
                throw new IllegalArgumentException("Cannot create selector for " + field, e);
            }
        }
        ItemSelector legacy = field.getAnnotation(ItemSelector.class);
        if (legacy == null) return null;
        return legacy.blocksOnly() ? new BlockProvider() : new ItemProvider();
    }

    void select(String value) {
        update(value);
        this.onChange.accept(value);
    }

    private void update(String value) {
        this.value = value;
        setTooltip(Tooltip.create(Component.literal(value)));
        this.entry = provider.resolve(value);
        setMessage(entry.name());
    }

    static void renderIcon(GuiGraphicsExtractor graphics, Font font, SelectorIcon icon, int x, int y) {
        if (icon == null) return;
        try {
            icon.render(graphics, x, y);
        } catch (RuntimeException ignored) {
            graphics.text(font, "?", x + 5, y + 4, 0xFFAAAAAA);
        }
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics) {
        int border = isFocused() ? 0xFFFFFFFF : 0xFF000000;
        graphics.fill(getX() - 1, getY() - 1, getRight() + 1, getBottom() + 1, border);
        graphics.fill(getX(), getY(), getRight(), getBottom(), active && isHovered ? 0xFF404040 : 0xFF202020);
        renderIcon(graphics, this.font, this.entry.icon(), getX() + 2, getY() + 2);
        graphics.text(this.font, this.font.plainSubstrByWidth(getMessage().getString(), Math.max(0, getWidth() - 36)),
                getX() + 22, getY() + 6, active ? 0xFFFFFFFF : 0xFF777777);
        graphics.text(this.font, Component.literal("▾"), getRight() - 10, getY() + 6, 0xFFAAAAAA);
    }

    private void open() {
        GuiSounds.playClick();
        this.open.accept(this);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (!active || !visible || event.button() != 1 || !isMouseOver(event.x(), event.y())) return false;
        open();
        return true;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (!active || !visible || !event.isConfirmation()) return false;
        open();
        return true;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        output.add(NarratedElementType.TITLE, getMessage().copy().append(" " + this.value));
    }
}
