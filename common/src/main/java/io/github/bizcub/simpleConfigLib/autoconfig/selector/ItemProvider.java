package io.github.bizcub.simpleConfigLib.autoconfig.selector;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class ItemProvider implements StringSelectorProvider {
    private final boolean blocksOnly;

    public ItemProvider() {
        this(false);
    }

    protected ItemProvider(boolean blocksOnly) {
        this.blocksOnly = blocksOnly;
    }

    @Override
    public boolean allowCustomValues() {
        return false;
    }

    @Override
    public List<SelectorEntry> entries() {
        return BuiltInRegistries.ITEM.stream()
                .filter(item -> !blocksOnly || item == Items.AIR
                        || item instanceof BlockItem block && block.getBlock().asItem() == item)
                .map(this::entry)
                .sorted(Comparator.comparing(entry -> entry.name().getString().toLowerCase(Locale.ROOT)))
                .toList();
    }

    @Override
    public SelectorEntry resolve(String value) {
        Identifier id = Identifier.tryParse(value);
        if (id != null) {
            if (blocksOnly && BuiltInRegistries.BLOCK.containsKey(id)) {
                var block = BuiltInRegistries.BLOCK.getValue(id);
                if (block == Blocks.AIR) return entry(Items.AIR);
                if (block.asItem() instanceof BlockItem item && item.getBlock() == block) return entry(item);
            } else if (!blocksOnly && BuiltInRegistries.ITEM.containsKey(id)) {
                return entry(BuiltInRegistries.ITEM.getValue(id));
            }
        }
        return SelectorEntry.missing(value, SelectorIcon.item(previewStack(Items.BARRIER)));
    }

    private SelectorEntry entry(Item item) {
        if (blocksOnly && item == Items.AIR) {
            return new SelectorEntry(BuiltInRegistries.BLOCK.getKey(Blocks.AIR).toString(), Blocks.AIR.getName());
        }
        String id = (blocksOnly ? BuiltInRegistries.BLOCK.getKey(((BlockItem) item).getBlock())
                : BuiltInRegistries.ITEM.getKey(item)).toString();
        ItemStack stack = previewStack(item);
        return new SelectorEntry(id, previewName(item, stack), SelectorIcon.item(stack));
    }

    static ItemStack previewStack(Item item) {
        if (BuiltInRegistries.ITEM.wrapAsHolder(item).areComponentsBound()) return item.getDefaultInstance();
        return new ItemStack(Holder.direct(item, DataComponentMap.builder()
                .set(DataComponents.ITEM_NAME, Component.translatable(item.getDescriptionId()))
                .set(DataComponents.ITEM_MODEL, BuiltInRegistries.ITEM.getKey(item))
                .build()));
    }

    static Component previewName(Item item, ItemStack stack) {
        return BuiltInRegistries.ITEM.wrapAsHolder(item).areComponentsBound() ? stack.getHoverName() : Component.translatable(item.getDescriptionId());
    }
}
