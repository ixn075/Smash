package de.ixn075.smash.api.inventory;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

public class SmashInventory {

    private Inventory inventory;
    private Component name;
    private Player holder;
    private int slots;

    public SmashInventory(Component name, Player holder) throws IllegalArgumentException {
        new SmashInventory(name, holder, 1);
    }

    public SmashInventory(Component name, Player holder, int factor) throws IllegalArgumentException {
        // Factor 6 is the highest valid number available to create an inventory in Minecraft.
        // This means the inventory will have 9 * 6 (= 54) slots
        // If factor is greater than 6, use 6 as factor.
        this.slots = factor > 6 ? 54 : 9 * factor;
        this.name = name;
        this.holder = holder;
        this.inventory = Bukkit.createInventory(holder, slots, name);
    }

    public SmashInventory clear() {
        this.inventory.clear();
        return this;
    }

    public SmashInventory add(ItemStack @NonNull ... items) {
        for (ItemStack item : items) {
            this.inventory.addItem(item);
        }
        return this;
    }

    public SmashInventory set(ItemStack item, int slot) {
        this.inventory.setItem(slot, item);
        return this;
    }

    public SmashInventory remove(Material material) {
        this.inventory.remove(material);
        return this;
    }

    public SmashInventory remove(ItemStack item) {
        this.inventory.removeItem(item);
        return this;
    }

    public SmashInventory remove(int slot) {
        this.inventory.setItem(slot, null);
        return this;
    }

    public void open() {
        holder.openInventory(inventory);
    }

    public void then(@NotNull Consumer<Inventory> consumer) {
        consumer.accept(inventory);
    }

    public SmashInventory edit(@NotNull Consumer<Editor> consumer) {
        Editor editor = new Editor(this);
        consumer.accept(editor);
        return this;
    }

    /**
     * A record class for an inventory edit instance.
     *
     * @param smashInventory The instance of the inventory smashInventory
     */
    public record Editor(SmashInventory smashInventory) {

        public void add(ItemStack... itemStack) {
            smashInventory.then(inventory -> inventory.addItem(itemStack));
        }

        public void set(int index, ItemStack itemStack) {
            smashInventory.then(inventory -> inventory.setItem(index, itemStack));
        }

        public void clear() {
            smashInventory.then(Inventory::clear);
        }

        public void remove(Material material) {
            smashInventory.then(inventory -> inventory.remove(material));
        }

        public void remove(ItemStack itemStack) {
            smashInventory.then(inventory -> inventory.remove(itemStack));
        }

        public void remove(int index) {
            smashInventory.then(inventory -> inventory.setItem(index, new ItemStack(Material.AIR)));
        }
    }
}
