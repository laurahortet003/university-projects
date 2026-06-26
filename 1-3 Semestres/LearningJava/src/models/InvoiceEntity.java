package models;

import java.sql.Timestamp;

import java.util.List;

public class InvoiceEntity {

	private String code;
	private Timestamp date;
	private List<ProductEntity> products;
	private double total;
	private UserEntity user;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public Timestamp getDate() {
		return date;
	}

	public void setDate(Timestamp date) {
		this.date = date;
	}

	public List<ProductEntity> getProducts() {
		return products;
	}

	public void setProducts(List<ProductEntity> products) {
		this.products = products;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public UserEntity getUser() {
		return user;
	}

	public void setUser(UserEntity user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "InvoiceEntity [code=" + code + ", date=" + date + ", products=" + products + ", total=" + total
				+ ", user=" + user + "]";
	}

}
