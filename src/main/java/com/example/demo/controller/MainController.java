package com.example.demo.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dao.BuyRepositoryDao;
import com.example.demo.dao.ProductRepositoryDao;
import com.example.demo.dao.SaleRepositoryDao;
import com.example.demo.entity.BuyEntity;
import com.example.demo.entity.SaleEntity;

@Controller
public class MainController {

	private final BuyRepositoryDao buyRepo;
	private final SaleRepositoryDao saleRepo;
	private final ProductRepositoryDao productRepo;

	public MainController(BuyRepositoryDao buyRepo,
			SaleRepositoryDao saleRepo,
			ProductRepositoryDao productRepo) {
		this.buyRepo = buyRepo;
		this.saleRepo = saleRepo;
		this.productRepo = productRepo;
	}

	// -------------------------
	// メニュー
	// -------------------------
	@GetMapping("/menu")
	public String menu() {
		return "menu";
	}

	// -------------------------
	// 売上入力画面
	// -------------------------
	@GetMapping("/sale")
	public String salePage(Model model) {
		model.addAttribute("sale", new SaleEntity());
		model.addAttribute("productList", productRepo.searchDb());
		return "sale";
	}

	// -------------------------
	// 仕入入力画面
	// -------------------------
	@GetMapping("/buy")
	public String buyPage(Model model) {
		model.addAttribute("buy", new BuyEntity());
		model.addAttribute("productList", productRepo.searchDb());
		return "buy";
	}

	// -------------------------
	// 仕入一覧
	// -------------------------
	@GetMapping("/buyList")
	public String buyList(Model model) {
		model.addAttribute("buyList", buyRepo.searchDb());
		return "buyList";
	}

	// -------------------------
	// 仕入登録
	// -------------------------
	@PostMapping("/buy")
	public String buy(BuyEntity b) {

		if (b.getBuyDate() == null) {
			b.setBuyDate(LocalDate.now());
		}

		buyRepo.insert(b);
		return "redirect:/buyList";
	}

	// -------------------------
	// 仕入削除
	// -------------------------
	@GetMapping("/del/{id}")
	public String delete(@PathVariable Long id) {
		buyRepo.deleteDb(id);
		return "redirect:/buyList";
	}

	// -------------------------
	// 売上登録
	// -------------------------
	@PostMapping("/sale")
	public String sale(SaleEntity s) {

		if (s.getSaleDate() == null) {
			s.setSaleDate(LocalDate.now());
		}

		saleRepo.insert(s);
		return "redirect:/menu";
	}

	// -------------------------
	// 売上一覧
	// -------------------------
	@GetMapping("/saleList")
	public String saleList(Model model) {
		model.addAttribute("saleList", saleRepo.searchDb());
		return "saleList";
	}

	// -------------------------
	// 売上削除
	// -------------------------
	@GetMapping("/saleDel/{id}")
	public String saleDelete(@PathVariable Long id) {
		saleRepo.deleteDb(id);
		return "redirect:/saleList";
	}

	// -------------------------
	// 日次レポート
	// -------------------------
	@GetMapping("/report")
	public String report(Model model) {

		// ✅ Stringで統一（これが超重要）
		Map<String, Integer> dailySales = new HashMap<>();
		Map<String, Integer> dailyPurchase = new HashMap<>();
		Map<String, Integer> dailyProfit = new HashMap<>();
		Set<String> allDates = new TreeSet<>();

		List<BuyEntity> buyList = buyRepo.searchDb();
		List<SaleEntity> saleList = saleRepo.searchDb();

		System.out.println("仕入件数 = " + buyList.size());
		System.out.println("売上件数 = " + saleList.size());

		// -------------------------
		// ① 仕入
		// -------------------------
		for (BuyEntity b : buyList) {

			String date = b.getBuyDate().toString(); // ✅ String化
			int purchase = b.getQuantity() * b.getUnitPrice1();

			dailyPurchase.put(
					date,
					dailyPurchase.getOrDefault(date, 0) + purchase);
		}

		// -------------------------
		// ② 売上
		// -------------------------
		for (SaleEntity s : saleList) {

			String date = s.getSaleDate().toString(); // ✅ String化

			System.out.println("数量 = " + s.getQuantity());
			System.out.println("日付 = " + date);

			int sellPrice = 0;

			if (!buyList.isEmpty()) {
				sellPrice = buyList.get(0).getUnitPrice2();
			}

			  System.out.println("売値 = " + sellPrice);

			    int sales = s.getQuantity() * sellPrice;

			
			dailySales.put(
					date,
					dailySales.getOrDefault(date, 0) + sales);
		}

		// -------------------------
		// ③ 日付統合
		// -------------------------
		allDates.addAll(dailySales.keySet());
		allDates.addAll(dailyPurchase.keySet());

		// -------------------------
		// ④ 利益
		// -------------------------
		for (String date : allDates) {

			int sales = dailySales.getOrDefault(date, 0);
			int purchase = dailyPurchase.getOrDefault(date, 0);

			dailyProfit.put(date, sales - purchase);
		}

		// ✅ デバッグ確認
		System.out.println("dailySales = " + dailySales);
		System.out.println("dailyPurchase = " + dailyPurchase);
		System.out.println("dailyProfit = " + dailyProfit);

		model.addAttribute("allDates", allDates);
		model.addAttribute("dailySales", dailySales);
		model.addAttribute("dailyPurchase", dailyPurchase);
		model.addAttribute("dailyProfit", dailyProfit);

		return "report";
	}
}