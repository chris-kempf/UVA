package com.kempf.uva1598;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int orders;
		boolean output = false;

		while ( ( orders = reader.nextInt() ) != -1 ) {
			if ( output ) {
				buffer.append( '\n' );
			}

			Market market = new Market();
			market.setBuffer( buffer );

			for ( int id = 1; id <= orders; ++id ) {
				MarketAction action = MarketAction.valueOf( reader.next() );

				if ( action == MarketAction.BUY ) {
					market.processBuy( new Order( reader.nextInt(), reader.nextInt(), id ) );
				} else if ( action == MarketAction.SELL ) {
					market.processSell( new Order( reader.nextInt(), reader.nextInt(), id ) );
				} else {
					market.processCancel( reader.nextInt() );
				}
			}

			output = true;
		}

		System.out.print( buffer );
	}

	protected static enum MarketAction {
		BUY, SELL, CANCEL;
	}

	protected static class Market {
		private MarketSide buy = new MarketSide( true );
		private MarketSide sell = new MarketSide( false );
		private Map<Integer, Order> idToBuys = new HashMap<Integer, Order>();
		private Map<Integer, Order> idToSells = new HashMap<Integer, Order>();
		private StringBuilder buffer = new StringBuilder();

		public void setBuffer( StringBuilder buffer ) {
			this.buffer = buffer;
		}

		public void processBuy( Order order ) {
			idToBuys.put( order.id, order );

			fill( sell, order );
			if ( order.lots > 0 ) {
				buy.addOrder( order );
			}

			quote();
		}

		public void processSell( Order order ) {
			idToSells.put( order.id, order );

			fill( buy, order );
			if ( order.lots > 0 ) {
				sell.addOrder( order );
			}

			quote();
		}

		private void quote() {
			buffer.append( "QUOTE " );
			Depth buyDepth = buy.getClearingDepth();

			if ( buyDepth.equals( Depth.NO_DEPTH ) ) {
				buffer.append( "0 0 - " );
			} else {
				buffer.append( buyDepth.getDepth() ).append( ' ' ).append( buyDepth.getPrice() ).append( " - " );
			}

			Depth sellDepth = sell.getClearingDepth();
			if ( sellDepth.equals( Depth.NO_DEPTH ) ) {
				buffer.append( "0 99999" );
			} else {
				buffer.append( sellDepth.getDepth() ).append( ' ' ).append( sellDepth.getPrice() );
			}

			buffer.append( '\n' );
		}

		private boolean fill( MarketSide side, Order order ) {
			int lotsToFill = order.lots;
			boolean executed = false;

			while ( lotsToFill > 0 && side.canMatch( order ) ) {
				executed = true;
				Depth depth = side.getClearingDepth();
				int filled = depth.match( order, buffer );

				order.lots -= filled;
				if ( depth.depth == 0 ) {
					side.updateClearingDepth();
				}

				lotsToFill -= filled;
			}

			return executed;
		}

		public void processCancel( int orderId ) {
			if ( idToBuys.containsKey( orderId ) ) {
				buy.cancelOrder( idToBuys.remove( orderId ) );
			} else if ( idToSells.containsKey( orderId ) ) {
				sell.cancelOrder( idToSells.remove( orderId ) );
			}

			quote();
		}

	}

	protected static class MarketSide {
		private boolean buy;
		private List<Depth> depth = new ArrayList<Depth>();
		private Depth searcher = new Depth();

		public MarketSide( boolean buy ) {
			this.buy = buy;
		}

		public void addOrder( Order order ) {
			searcher.price = order.price;
			int insert = Collections.binarySearch( depth, searcher );

			if ( insert < 0 ) {
				insert = -( insert + 1 );
				depth.add( insert, new Depth( order ) );
			} else {
				depth.get( insert ).addOrder( order );
			}
		}

		public void updateClearingDepth() {
			if ( buy ) {
				depth.remove( depth.size() - 1 );
			} else {
				depth.remove( 0 );
			}
		}

		public void cancelOrder( Order order ) {
			searcher.price = order.price;
			int cancelBucket = Collections.binarySearch( depth, searcher );

			if ( cancelBucket >= 0 ) {
				Depth d = depth.get( cancelBucket );
				d.cancelOrder( order );

				if ( d.getDepth() == 0 ) {
					depth.remove( cancelBucket );
				}
			}
		}

		public Depth getDepthAtPrice( int price ) {
			searcher.price = price;
			int bucket = Collections.binarySearch( depth, searcher );

			if ( bucket >= 0 ) {
				return depth.get( bucket );
			} else {
				return Depth.NO_DEPTH;
			}
		}

		public boolean canMatch( Order order ) {
			Depth matchingDepth = getClearingDepth();
			if ( matchingDepth.equals( Depth.NO_DEPTH ) ) {
				return false;
			}

			if ( buy ) {
				return matchingDepth.price >= order.price;
			} else {
				return matchingDepth.price <= order.price;
			}
		}

		public Depth getClearingDepth() {
			if ( depth.isEmpty() ) {
				return Depth.NO_DEPTH;
			}

			return buy ? depth.get( depth.size() - 1 ) : depth.get( 0 );
		}
	}

	protected static class Depth implements Comparable<Depth> {
		protected static final Depth NO_DEPTH = new Depth();

		private int price;
		private Queue<Order> orders = new LinkedList<Order>();
		private int depth;

		public Depth() {

		}

		public Depth( Order order ) {
			addOrder( order );
			this.price = order.price;
		}

		public void cancelOrder( Order order ) {
			int depthToRemove = 0;

			for ( Order o : orders ) {
				if ( o.id == order.id ) {
					depthToRemove = o.lots;
				}
			}

			depth -= depthToRemove;
			orders.remove( order );
		}

		public void addOrder( Order order ) {
			depth += order.lots;
			orders.add( order );
		}

		public int getDepth() {
			return depth;
		}

		public int getPrice() {
			return price;
		}

		public int openOrders() {
			return orders.size();
		}

		public int match( Order order, StringBuilder buffer ) {
			int leftToFill = order.lots;

			while ( leftToFill > 0 && !orders.isEmpty() ) {
				Order next = orders.peek();

				if ( next.lots > leftToFill ) {
					next.lots -= leftToFill;
					buffer.append( "TRADE " ).append( leftToFill ).append( ' ' ).append( price ).append( '\n' );
					leftToFill = 0;
				} else {
					orders.remove();
					leftToFill -= next.lots;
					buffer.append( "TRADE " ).append( next.lots ).append( ' ' ).append( price ).append( '\n' );
				}
			}

			int filled = order.lots - leftToFill;
			depth -= filled;
			return filled;
		}

		@Override
		public int compareTo( Depth o ) {
			return price - o.price;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + depth;
			result = prime * result + price;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Depth other = (Depth) obj;
			if ( depth != other.depth )
				return false;
			if ( price != other.price )
				return false;
			return true;
		}

	}

	protected static class Order {
		private int lots;
		private int price;
		private int id;

		public Order( int lots, int price, int id ) {
			this.lots = lots;
			this.price = price;
			this.id = id;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + id;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			Order other = (Order) obj;
			if ( id != other.id )
				return false;
			return true;
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
