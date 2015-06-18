package com.kempf.uva301;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int capacity = reader.nextInt();
			int endStationNumber = reader.nextInt();
			int ticketOrders = reader.nextInt();

			if ( capacity == 0 && endStationNumber == 0 && ticketOrders == 0 ) {
				break;
			}

			List<TicketOrder> orders = new ArrayList<TicketOrder>();
			for ( int i = 0; i < ticketOrders; ++i ) {
				orders.add( new TicketOrder( reader ) );
			}

			Collections.sort( orders );
		}
	}

	private void takeTickets( int capacity, List<TicketOrder> orders ) {

	}

	private static class TicketOrder implements Comparable<TicketOrder> {
		private int start;
		private int end;
		private int pass;
		private int cost;

		public TicketOrder( InputReader reader ) {
			start = reader.nextInt();
			end = reader.nextInt();
			pass = reader.nextInt();
			cost = pass * ( end - start + 1 );
		}

		@Override
		public int compareTo( TicketOrder o ) {
			return start - o.start;
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
