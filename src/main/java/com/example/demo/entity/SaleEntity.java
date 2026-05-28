package com.example.demo.entity;

import java.time.LocalDate;

public class SaleEntity {

	private int id;
	private int productId;
	private int quantity;
	private int unitPrice;
	private int unitPrice2;
	private LocalDate saleDate;
	
	//コンストラクタ
	public SaleEntity() {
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

	public int getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(int unitPrice) {
		this.unitPrice = unitPrice;
	}
	
	public int getUnitPrice2() {
		return unitPrice2;
	}

	public void setUnitPrice2(int unitPrice2) {
		this.unitPrice2 = unitPrice2;
	}
	
	
	
	

	public LocalDate getSaleDate() {
		return saleDate;
	}

	public void setSaleDate(LocalDate saleDate) {
		this.saleDate = saleDate;
	}
}


