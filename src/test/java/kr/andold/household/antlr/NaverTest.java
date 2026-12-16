package kr.andold.household.antlr;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import kr.andold.household.service.parser.HouseholdParserService;
import kr.andold.household.web.StatementForm;
import kr.andold.utils.Utility;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class NaverTest {
	private static final List<StatementForm> LIST_STATEMENT = kr.andold.household.web.StatementForm.LIST_STATEMENT;

	@BeforeEach
	public void setUp() throws Exception {
		log.info(Utility.HR);
		LIST_STATEMENT.clear();
	}

	@Test
	public void testNaverMailAuctionPayCard() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-AuctionPayCard.html", "네이버");
		assertEquals(3, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailNaverPayCancelPurchaseMultipleProduct() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-CancelPurchaseMultipleProduct.html", "네이버");
		assertEquals(4, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailNaverPayCancelPurchaseMultipleProduct20261008() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-CancelPurchaseMultipleProduct-20261008.html", "네이버");
		assertEquals(6, LIST_STATEMENT.size());
		assertEquals("[구매취소] 추가상품 스포츠루프", LIST_STATEMENT.get(3).getTitle());
		assertEquals("[구매취소] 추가상품 41mm(Series 7-9)", LIST_STATEMENT.get(4).getTitle());
		assertEquals(28700, LIST_STATEMENT.get(5).getOutcome());
	}

	@Test
	public void testNaverPayMoneyCoardText() throws Exception {
		HouseholdParserService.testTextFile("samples-Naver/NaverPay-MoneyCard.txt", "기본");
		assertEquals(4, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailNaverPay20250717text() throws Exception {
		HouseholdParserService.testTextFile("samples-Naver/Naver-Mail-NaverPay-NaverPay-20250717.txt", "네이버");
		assertEquals(2, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailNaverPay20250717() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-NaverPay-20250717.html", "네이버");
		assertEquals(11, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailShillaBakery() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-ShillaBakery.html", "네이버");
		assertEquals(4, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailNaverPay() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-NaverPay.html", "네이버");
		assertEquals(1, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailAuction() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-Auction.html");
		assertEquals(3, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailPayOrderAppend() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-Order-AdditionalProduct.html");
		assertEquals(2, LIST_STATEMENT.size());
	}

	@Test
	public void testnaverNaverPayCancelPay() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-CancelPayment-Refund.html");
		assertEquals(1, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailPayCancelSell() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-CancelSale.html");
		assertEquals(4, LIST_STATEMENT.size());	//	상품 3건 + 상품별 배송비 1건
		assertCancelSaleRefund(40900);
	}

	@Test
	public void testNaverMailPayCancelSell20261216() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-CancelSale-20261216.html", "네이버");
		assertEquals(1, LIST_STATEMENT.size());
		assertCancelSaleRefund(29900);
	}

	@Test
	public void testNaverMailPayCancelSell20261216WithoutProducer() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-CancelSale-20261216.html");
		assertEquals(1, LIST_STATEMENT.size());
		assertCancelSaleRefund(29900);
	}

	//	판매취소는 모두 환불(income)로 기록되고, 합계가 메일의 주문금액과 같아야 한다
	private void assertCancelSaleRefund(int expectedTotal) {
		int total = 0;
		for (StatementForm statement : LIST_STATEMENT) {
			assertTrue(statement.getTitle().startsWith("[판매취소]"), statement.getTitle());
			assertNull(statement.getOutcome(), statement.getTitle());
			total += statement.getIncome();
		}
		assertEquals(expectedTotal, total);
	}

	@Test
	public void testNaverMailPayCancelBuy() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-CancelPurchase.html");
		assertEquals(3, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMail11Street() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-11st.html", "네이버");
		assertEquals(5, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailPayOrderDeliberyError() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-DeliveryChargeError.html", "네이버");
		assertEquals(2, LIST_STATEMENT.size());
		assertEquals(19900, LIST_STATEMENT.get(1).getOutcome());
	}

	@Test
	public void testNaverMailPayOrder2() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-Order2.html");
		assertEquals(2, LIST_STATEMENT.size());
	}

	@Test
	public void testNaverMailPayOrder() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-Order.html");
		assertEquals(3, LIST_STATEMENT.size());
	}

	/**
	 * NaverMail NaverPay 구글
	 */
	@Test
	public void testNaverMailPayGoogle() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-Google.html");
		assertEquals(1, LIST_STATEMENT.size());
	}

	/**
	 * NaverMail NaverPay 예약구매
	 */
	@Test
	public void testNaverMailPayReserveOrder() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-PurchaseReservation.html");
		assertEquals(1, LIST_STATEMENT.size());
	}

	/**
	 * NaverMail NaverPay 배달의민족
	 */
	@Test
	public void testnaverNaverPayDeliveryRace() throws Exception {
		HouseholdParserService.testHtmlFile("samples-Naver/Naver-Mail-NaverPay-Baemin.html");
		assertEquals(1, LIST_STATEMENT.size());
	}

}
