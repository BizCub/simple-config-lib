package io.github.bizcub.simpleConfigLib.autoconfig.selector;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

@FunctionalInterface
public interface SelectorIcon {
    void render(GuiGraphicsExtractor graphics, int x, int y);

    static SelectorIcon item(ItemStack stack) {
        return (graphics, x, y) -> graphics.fakeItem(stack, x, y);
    }

    static SelectorIcon texture(Identifier texture) {
        return (graphics, x, y) -> graphics.blit(GuiPipeline.TEXTURED, texture, x, y, 0, 0, 16, 16, 16, 16);
    }

    static SelectorIcon sprite(Identifier sprite) {
        return (graphics, x, y) -> graphics.blitSprite(GuiPipeline.TEXTURED, sprite, x, y, 16, 16);
    }
}
