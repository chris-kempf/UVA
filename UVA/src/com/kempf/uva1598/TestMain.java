package com.kempf.uva1598;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.kempf.uva1598.Main.Depth;
import com.kempf.uva1598.Main.Market;
import com.kempf.uva1598.Main.MarketSide;
import com.kempf.uva1598.Main.Order;

public class TestMain {

	@Test
	public void testDepth() {
		Order order = new Order( 10, 25, 1 );
		Depth depth = new Depth( order );
		assertEquals( 10, depth.getDepth() );

		depth.addOrder( new Order( 75, 25, 2 ) );
		assertEquals( 85, depth.getDepth() );

		Order match = new Order( 50, 25, 3 );
		assertEquals( 50, depth.match( match, new StringBuilder() ) );
		assertEquals( 35, depth.getDepth() );
		assertEquals( 1, depth.openOrders() );
	}

	@Test
	public void testBuyMarket() {
		MarketSide buy = new MarketSide( true );
		buy.addOrder( new Order( 10, 34, 1 ) );
		buy.addOrder( new Order( 25, 34, 2 ) );
		buy.addOrder( new Order( 1, 40, 3 ) );

		assertEquals( 1, buy.getClearingDepth().getDepth() );
		assertEquals( 40, buy.getClearingDepth().getPrice() );
		assertTrue( buy.canMatch( new Order( 3, 40, 4 ) ) );
		assertTrue( buy.canMatch( new Order( 3, 39, 4 ) ) );
		assertFalse( buy.canMatch( new Order( 3, 41, 4 ) ) );
	}

	@Test
	public void testBuyCancel() {
		MarketSide buy = new MarketSide( true );
		buy.addOrder( new Order( 10, 34, 1 ) );
		buy.addOrder( new Order( 25, 34, 2 ) );
		buy.addOrder( new Order( 1, 40, 3 ) );

		buy.cancelOrder( new Order( 25, 34, 2 ) );
		assertEquals( 10, buy.getDepthAtPrice( 34 ).getDepth() );
	}

	@Test
	public void testMarket() {
		Market market = new Market();
		market.processBuy( new Order( 20, 45, 1 ) );
		market.processBuy( new Order( 15, 46, 2 ) );
		market.processSell( new Order( 20, 50, 3 ) );
		market.processBuy( new Order( 25, 44, 4 ) );
	}
}
