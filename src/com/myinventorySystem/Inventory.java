package com.myinventorySystem;

public class Inventory {
	public static void main(String[] args) {

		InventoryItem item1 = new InventoryItem("pen",50);
		System.out.println("For item1 : "+item1.getItemName());
		System.out.println("*************************************************");
		InventoryItem.setPin(963);
		item1.display();
		System.out.println();
		item1.addToInventory(10);
		System.out.println();
		System.out.println("_______________________________________________________________________");
		InventoryItem item2 = new InventoryItem("Pencil",10);
		System.out.println("For item2: "+item2.getItemName());
		System.out.println("*************************************************");
		item2.display();
		System.out.println("_______________________________________________________________________");
		System.out.println();
		item2.addToInventory(20);
		System.out.println();
		item2.removeFromInventory(5);
		System.out.println();
		InventoryItem.getTotalItems(963);
	}
}
