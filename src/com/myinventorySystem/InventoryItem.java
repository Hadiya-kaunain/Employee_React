package com.myinventorySystem;

public class InventoryItem {
	private static int totalItems;
	private String itemName;
	private int quantity;
	private static int pin;

	public InventoryItem(String itemName, int quantity) {

		this.itemName = itemName;
		this.quantity = quantity;
		InventoryItem.totalItems += quantity;
		
	}
	
	
	public String getItemName() {
		return itemName;
	}


	public void setItemName(String itemName) {
		this.itemName = itemName;
	}


	static void setPin(int pin) {
		InventoryItem.pin=pin;
	}
	static void getTotalItems(int password) {
		if(password==pin) {
			System.out.println("Total Number of Item in shope is " + InventoryItem.totalItems);
		}
		else
			System.out.println("Please insert valid pin");
	}

	void addToInventory(int amount) {
		if(amount>0) {
			this.quantity = this.quantity + amount;
			InventoryItem.totalItems = InventoryItem.totalItems + amount;
			System.out.println("Total Quantity in stock after adding " + amount + " " + itemName + " = " + quantity);
			System.out.println("Total Item in Inventory system after adding different stock = " + InventoryItem.totalItems);
			System.out.println("============================================================================================");
		}
		else
			System.out.println("Please insert valid amount");
	}

	void removeFromInventory(int amount) {
		if(amount>0) {
			if (quantity > amount) {
				this.quantity = this.quantity - amount;
				InventoryItem.totalItems = InventoryItem.totalItems - amount;
				System.out.println("Total Quantity in stock after selling "+amount+" "+itemName+" = "+quantity);
				System.out.println("Total Item in Inventory system after selling different stock = " + InventoryItem.totalItems);
				System.out.println("============================================================================================");

			} else {
				System.out.println("Insufficient items: Your required number of item is too high to process this transaction.");
				System.out.println("============================================================================================");
			}

			int remaining = this.quantity - amount;
			if (remaining > 10) {
				System.out.println("only 10 items are left : Add " + itemName + " in stock");
			}

		}
		else
			System.out.println("Please insert valid amount");
		
	}

	void display() {
		System.out.println("Item name = " + itemName);
		System.out.println("Total quantity = " + quantity);
		System.out.println("============================================================================================");

	}



}
