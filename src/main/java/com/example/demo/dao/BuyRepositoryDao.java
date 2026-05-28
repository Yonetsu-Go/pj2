package com.example.demo.dao;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.BuyEntity;

@Repository
public class BuyRepositoryDao {

	private final JdbcTemplate jdbcTemplate;

	public BuyRepositoryDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	//登録処理
	public void insert(BuyEntity b) {
		jdbcTemplate.update(
				"insert into buy(product_id, quantity, unit_price1, unit_price2, buy_date) values(?, ?, ?, ?, ?)",
				b.getProductId(),
				b.getQuantity(),
				b.getUnitPrice1(),
				b.getUnitPrice2(),
				Date.valueOf(b.getBuyDate()));
	}

	public void deleteDb(Long id) {
		//コンソール表示
		System.out.println("id:" + id + "番を削除しました。");

		//DBからデータを削除
		jdbcTemplate.update("delete from buy where id = ?", id);
	}

	//検索処理
	public List<BuyEntity> searchDb() {

		String sql = "select * from buy";

		List<Map<String, Object>> resultsDb1 = jdbcTemplate.queryForList(sql);

		List<BuyEntity> resultDb2 = new ArrayList<BuyEntity>();

		for (Map<String, Object> result1 : resultsDb1) {

			BuyEntity b = new BuyEntity();

			b.setId(((Number) result1.get("id")).intValue());
			b.setProductId(((Number) result1.get("product_id")).intValue());
			b.setQuantity(((Number) result1.get("quantity")).intValue());
			b.setUnitPrice1(((Number) result1.get("unit_price1")).intValue());
			b.setUnitPrice2(((Number) result1.get("unit_price2")).intValue());
			b.setBuyDate(((Date) result1.get("buy_date")).toLocalDate());

			resultDb2.add(b);
		}

		return resultDb2;
	}

}
