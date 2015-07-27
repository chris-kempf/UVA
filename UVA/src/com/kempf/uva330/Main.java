package com.kempf.uva330;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeMap;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String record;
		InventoryManager manager = new InventoryManager();

		while ( ( record = reader.readln() ) != null ) {
			record = record.trim();

			if ( "*".equals( record ) ) {
				break;
			}

			manager.processRecord( record );
		}

		System.out.print( manager.buffer );
	}

	private static class InventoryManager {
		private static final String HEADER = "                  INVENTORY REPORT\n";
		private static final String INV_H1 = "Item Name     Buy At      Sell At      On Hand        Value\n";
		private static final String INV_H2 = "---------     ------      -------      -------        -----\n";
		private static final String BOTTOM_LINE = "------------------------\n";
		private static final String TV = "Total value of inventory";
		private static final String GL = "Profit since last report";

		private TreeMap<String, InventoryItem> nameToItem = new TreeMap<String, InventoryItem>();
		private double glSinceLastReport;
		private StringBuilder buffer = new StringBuilder( 16384 );

		public void processRecord( String record ) {
			StringTokenizer tokes = new StringTokenizer( record );
			if ( tokes.countTokens() == 0 ) {
				return;
			}

			String actionName = tokes.nextToken();
			Action action = Action.new_;
			if ( !"new".equals( actionName ) ) {
				action = Action.valueOf( actionName );
			}

			switch ( action ) {
				case new_ :
					processNew( tokes );
					break;
				case delete :
					processDelete( tokes );
					break;
				case buy :
					processBuy( tokes );
					break;
				case sell :
					processSell( tokes );
					break;
				case report :
					processReport( tokes );
					break;
			}
		}

		private void processReport( StringTokenizer tokes ) {
			buffer.append( HEADER );
			buffer.append( INV_H1 );
			buffer.append( INV_H2 );
			double tv = 0.0;

			for ( String item : nameToItem.keySet() ) {
				InventoryItem inv = nameToItem.get( item );
				inv.appendInventoryReport( buffer );
				tv += inv.totalCost();
			}

			buffer.append( BOTTOM_LINE );
			buffer.append( TV ).append( String.format( "%35.2f", tv ) ).append( '\n' );
			buffer.append( GL ).append( String.format( "%35.2f", glSinceLastReport ) ).append( '\n' );
			buffer.append( '\n' );

			glSinceLastReport = 0.0;
		}

		private void processDelete( StringTokenizer tokes ) {
			delete( tokes.nextToken() );
		}

		private void processNew( StringTokenizer tokes ) {
			addItem( new InventoryItem( tokes ) );
		}

		private void processBuy( StringTokenizer tokes ) {
			buyItems( tokes.nextToken(), Integer.parseInt( tokes.nextToken() ) );
		}

		private void processSell( StringTokenizer tokes ) {
			sellItems( tokes.nextToken(), Integer.parseInt( tokes.nextToken() ) );
		}

		private void sellItems( String itemName, int units ) {
			InventoryItem item = nameToItem.get( itemName );

			if ( item != null ) {
				glSinceLastReport += item.profitPerItem * units;
				item.sell( units );
			}
		}

		private void buyItems( String itemName, int units ) {
			InventoryItem item = nameToItem.get( itemName );

			if ( item != null ) {
				item.buy( units );
			}
		}

		private void addItem( InventoryItem item ) {
			nameToItem.put( item.name, item );
		}

		private void delete( String itemName ) {
			InventoryItem item = nameToItem.get( itemName );

			if ( item != null ) {
				glSinceLastReport -= item.totalCost();
				nameToItem.remove( itemName );
			}
		}

	}

	private static enum Action {
		new_,
		delete,
		buy,
		sell,
		report;
	}

	private static class InventoryItem {
		private String name;
		private double cost;
		private double salePrice;
		private double profitPerItem;
		private int units;

		public InventoryItem( StringTokenizer tokes ) {
			this( tokes.nextToken(), Double.parseDouble( tokes.nextToken() ), Double.parseDouble( tokes.nextToken() ) );
		}

		public InventoryItem( String name, double cost, double salePrice ) {
			this.name = name;
			this.cost = cost;
			this.salePrice = salePrice;
			profitPerItem = salePrice - cost;
		}

		public void appendInventoryReport( StringBuilder buffer ) {
			//			buffer.append( String.format( "%-10s%10.2f%13.2f%13d%13.2f", name, cost, salePrice, units, totalCost() ) ).append( '\n' );
			appendName( buffer );
			appendDouble( cost, 10, buffer );
			appendDouble( salePrice, 13, buffer );
			appendInt( units, 13, buffer );
			appendDouble( totalCost(), 13, buffer );
			buffer.append( '\n' );
		}

		private void appendInt( int inty, int spaces, StringBuilder buffer ) {
			String istr = String.valueOf( inty );
			int pad = spaces - istr.length();

			for ( int i = 0; i < pad; ++i ) {
				buffer.append( ' ' );
			}

			for ( char c : istr.toCharArray() ) {
				buffer.append( c );
			}
		}

		private void appendDouble( double d, int spaces, StringBuilder buffer ) {
			int inty = (int) Math.round( d * 100.0 );
			String istr = String.valueOf( inty );

			while ( istr.length() < 3 ) {
				istr = '0' + istr;
			}

			char[] intycs = istr.toCharArray();
			int pad = spaces - ( intycs.length + 1 );

			for ( int i = 0; i < pad; ++i ) {
				buffer.append( ' ' );
			}

			int decIdx = intycs.length - 2;
			for ( int i = 0; i < intycs.length; ++i ) {
				if ( decIdx == i ) {
					buffer.append( '.' );
				}

				buffer.append( intycs[i] );
			}
		}

		private void appendName( StringBuilder buffer ) {
			buffer.append( name );

			for ( int i = name.length(); i < 10; ++i ) {
				buffer.append( ' ' );
			}
		}

		public double totalCost() {
			return units * cost;
		}

		public void buy( int items ) {
			units += items;
		}

		public void sell( int items ) {
			units -= items;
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
