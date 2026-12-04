package com.pluralsight.menu;

public abstract class MenuItem implements Pricable {
    private String itemName;

    /**
     * Creates a menu item.
     *
     * @param itemName Item name.
     */
    public MenuItem(String itemName) {
        this.itemName = itemName;
    }

    /**
     * Gets item name.
     *
     * @return Item name.
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * Creates item description.
     *
     * @return Description.
     */
    public abstract String getDescription();
}
