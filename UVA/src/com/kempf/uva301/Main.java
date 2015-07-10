package com.kempf.uva301;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private static final int MAX_TICKETS = 22;

	private int maxProfit;
	private int[] empty = new int[ MAX_TICKETS ];
	private int[] memo = new int[ MAX_TICKETS ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int capacity = reader.nextInt();
			int endStationNumber = reader.nextInt();
			int ticketOrders = reader.nextInt();

			if ( capacity == 0 && endStationNumber == 0 && ticketOrders == 0 ) {
				break;
			}

			TicketOrder[] orders = new TicketOrder[ ticketOrders ];
			for ( int i = 0; i < ticketOrders; ++i ) {
				orders[i] = new TicketOrder( reader );
			}

			Arrays.sort( orders );
			takeTickets( capacity, orders, endStationNumber );
		}
	}

	private void takeTickets( int capacity, TicketOrder[] orders, int endStationNumber ) {
		maxProfit = 0;
		System.arraycopy( empty, 0, memo, 0, MAX_TICKETS );
		backtrack( capacity, orders, new boolean[ orders.length ], 0, endStationNumber, new int[ endStationNumber + 1 ] );
		System.out.println( maxProfit );
	}

	private void backtrack( int capacity, TicketOrder[] orders, boolean[] included, int ticketOrderIdx, int endStationNumber, int[] passByCar ) {
		if ( ticketOrderIdx == orders.length ) {
			int curProfit = calcProfit( orders, included, orders.length - 1 );

			if ( curProfit > maxProfit ) {
				maxProfit = curProfit;
			}
		} else {
			included[ticketOrderIdx] = true;

			if ( loadPassengers( orders[ticketOrderIdx], passByCar, capacity ) ) {
				backtrack( capacity, orders, included, ticketOrderIdx + 1, endStationNumber, passByCar );
			}
			unloadPassengers( orders[ticketOrderIdx], passByCar );

			included[ticketOrderIdx] = false;
			backtrack( capacity, orders, included, ticketOrderIdx + 1, endStationNumber, passByCar );
		}
	}

	private void unloadPassengers( TicketOrder order, int[] passByCar ) {
		for ( int sidx = order.start; sidx < order.end; ++sidx ) {
			passByCar[sidx] -= order.passengers;
		}
	}

	private boolean loadPassengers( TicketOrder order, int[] passByCar, int capacity ) {
		boolean passengersFit = true;

		for ( int sidx = order.start; sidx < order.end; ++sidx ) {
			passByCar[sidx] += order.passengers;

			if ( passByCar[sidx] > capacity ) {
				passengersFit = false;
			}
		}

		return passengersFit;
	}

	private int calcProfit( TicketOrder[] orders, boolean[] included, int endIdx ) {
		int profit = 0;

		for ( int i = 0; i <= endIdx; ++i ) {
			if ( included[i] ) {
				profit += orders[i].getCost();
			}
		}

		return profit;
	}

	private static class TicketOrder implements Comparable<TicketOrder> {
		private final int start;
		private final int end;
		private final int passengers;
		private final int cost;

		public TicketOrder( InputReader reader ) {
			start = reader.nextInt();
			end = reader.nextInt();
			passengers = reader.nextInt();
			cost = passengers * ( end - start );
		}

		public int getCost() {
			return cost;
		}

		@Override
		public int compareTo( TicketOrder o ) {
			int dif = start - o.start;

			if ( dif != 0 ) {
				return dif;
			}

			return o.passengers - passengers;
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
