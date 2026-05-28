package com.example.demo.entity;

import java.time.LocalDate;

public class BuyEntity {

	private int id;
	private int productId;
	private int quantity;
	private int unitPrice1;
	private int unitPrice2;
	private LocalDate buyDate;

	//コンストラクタ
	public BuyEntity() {
	}

	//ゲッターとセッター

	public int getId() {
		return id;
	}

	public void setId(int id) {
    this.id = id;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public int getUnitPrice1() {
		return unitPrice1;
	}
	
	public void setUnitPrice1(int unitPrice1) {
		this.unitPrice1 = unitPrice1;
	}
	
	public int getUnitPrice2() {
		return unitPrice2;
	}
	
	public void setUnitPrice2(int unitPrice2) {
		this.unitPrice2 = unitPrice2;
	}
	
	public LocalDate getBuyDate() {
		return buyDate;
	}
	
	public void setBuyDate(LocalDate buyDate) {
		this .buyDate = buyDate;
	}
}
