package com.example.demo.dao;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.SaleEntity;

@Repository
public class SaleRepositoryDao {

	private final JdbcTemplate jdbcTemplate;

	public SaleRepositoryDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	//登録処理
	public void insert(SaleEntity s) {
		jdbcTemplate.update(
				"insert into sale(product_id, quantity,sale_date) values(?,?,?)",
				s.getProductId(),
				s.getQuantity(),
				Date.valueOf(s.getSaleDate()));
	}

	//削除処理

	public void deleteDb(Long id) {
		jdbcTemplate.update("delete from sale where id = ?", id);
	}

	//全件取得（レポートで使う）
	public List<SaleEntity> searchDb() {

		String sql = "select * from sale";

		List<Map<String, Object>> results = jdbcTemplate.queryForList(sql);

		List<SaleEntity> list = new ArrayList<>();

		for (Map<String, Object> row : results) {

			SaleEntity s = new SaleEntity();

			s.setId(((Number) row.get("id")).intValue());
			s.setProductId(((Number) row.get("product_id")).intValue());
			s.setQuantity(((Number) row.get("quantity")).intValue());

			s.setSaleDate(((Date) row.get("sale_date")).toLocalDate());

			list.add(s);
		}

		return list;
	}
}
