package de.ixn075.smash.api.item;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/**
 * This class is a wrapper and provides a fluent API for creating {@link ItemStack} classes.
 */
public class Item {

    private final ItemStack itemStack;
    private final ItemMeta itemMeta;

    private Item() {
        throw new UnsupportedOperationException();
    }

    /**
     * Creates a new Item with the given {@link Material}, amount and display name.
     *
     * @param material    The material of the item.
     * @param amount      The amount of the item.
     * @param displayName The display name of the item.
     */
    public Item(Material material, int amount, Component displayName) {
        this(material, amount, displayName, List.of());
    }

    /**
     * Creates a new Item with the given {@link Material}, amount, display name and lore.
     *
     * @param material    The material of the item.
     * @param amount      The amount of the item.
     * @param displayName The display name of the item.
     * @param lore        The lore of them item.
     */
    public Item(Material material, int amount, Component displayName, List<Component> lore) throws RuntimeException {
        if (material == null) throw new NullPointerException("Material can not be null.");
        if (displayName == null) throw new NullPointerException("Display name can not be null.");
        if (lore == null) throw new NullPointerException("Item lore can not be null.");
        else {
            this.itemStack = new ItemStack(material, amount);
            this.itemMeta = itemStack.getItemMeta();
            this.itemMeta.displayName(displayName);
            this.itemMeta.lore(lore);
        }
    }

    /**
     * Gets the display name of the item.
     *
     * @return The display name of the item.
     */
    public Component name() {
        return itemMeta.displayName();
    }

    /**
     * Sets the display name of the item.
     *
     * @param name The name of the item.
     * @return The Item instance.
     */
    public Item name(Component name) {
        itemMeta.displayName(name);
        return this;
    }

    /**
     * Gets the lore of the item.
     *
     * @return The list of Component displayed.
     * @see Component
     */
    public List<Component> lore() {
        return itemMeta.lore();
    }

    /**
     * Sets the displayed lore of the item.
     *
     * @param lore The lore of the item.
     * @return The Item instance.
     */
    public Item lore(List<Component> lore) {
        itemMeta.lore(lore);
        return this;
    }

    /**
     * Sets the displayed lore of the item.
     *
     * @param lore The lore's of the item.
     * @return The Item instance.
     */
    public Item lore(Component... lore) {
        itemMeta.lore(Arrays.stream(lore).toList());
        return this;
    }

    /**
     * Sets the amount of the item.
     *
     * @param amount The amount of the item.
     * @return The amount of the item.
     */
    public Item amount(int amount) {
        itemStack.setAmount(amount);
        return this;
    }

    /**
     * Sets the unbreakable state of the item.
     *
     * @param unbreakable The unbreakable state.
     * @return The Item instance.
     */
    public Item unbreakable(boolean unbreakable) {
        itemMeta.setUnbreakable(unbreakable);
        return this;
    }

    /**
     * Sets the enchantment of the item.
     *
     * @param enchantment The enchantment of the item.
     * @return The Item instance.
     */
    public Item enchant(Enchantment enchantment, int level, boolean ignoreLevelRestriction) {
        itemMeta.addEnchant(enchantment, level, ignoreLevelRestriction);
        return this;
    }

    /**
     * Sets the item flags of the item.
     *
     * @param itemFlags The item flags of the item.
     * @return The Item instance.
     */
    public Item itemFlags(ItemFlag... itemFlags) {
        itemMeta.addItemFlags(itemFlags);
        return this;
    }

    public ItemStack build() {
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    /**
     * Builds the item and returns it with the {@link Consumer<ItemStack>}.
     */
    public void build(@NotNull Consumer<ItemStack> item) {
        if (itemStack != null && itemMeta != null) {
            itemStack.setItemMeta(itemMeta);
        }
        item.accept(itemStack);
    }
}
