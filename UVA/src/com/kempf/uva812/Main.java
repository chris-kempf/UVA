package com.kempf.uva812;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Y;
		int serial = 1;

		while ( ( Y = reader.nextInt() ) != 0 ) {
			if ( serial > 1 ) {
				buffer.append( '\n' );
			}

			Yard[] yards = new Yard[ Y ];
			for ( int y = 0; y < Y; ++y ) {
				yards[y] = new Yard();

				int P = reader.nextInt();
				for ( int p = 0; p < P; ++p ) {
					yards[y].addPrul( reader.nextInt() );
				}
			}

			shop( yards, serial );
			++serial;
		}

		System.out.print( buffer );
	}

	private void shop( Yard[] yards, int serial ) {
		List<Profit> ps = new ArrayList<Profit>();
		boolean processed = true;
		long totalSpent = 0;
		int prulsBought = 0;

		while ( processed ) {
			processed = false;

			if ( prulsBought == 161 || prulsBought == 442 ) {
				boolean f = true;
			}
			int maxProfitIdx = -1;
			long minCost = Integer.MAX_VALUE;
			for ( int yidx = 0; yidx < yards.length; ++yidx ) {
				if ( yards[yidx].havePrul() ) {
					int next = yards[yidx].next();

					if ( next < minCost ) {
						maxProfitIdx = yidx;
						minCost = next;
					}
				}
			}

			if ( maxProfitIdx != -1 ) {
				processed = true;
				++prulsBought;
				totalSpent += yards[maxProfitIdx].buy();
				long revenue = prulsBought * 10;
				ps.add( new Profit( revenue - totalSpent, prulsBought ) );
			}
		}

		output( ps, serial );
	}

	private void output( List<Profit> ps, int serial ) {
		buffer.append( "Workyards " ).append( serial ).append( '\n' );
		Collections.sort( ps );

		if ( ps.isEmpty() || ps.get( 0 ).profit < 0 ) {
			buffer.append( "Maximum profit is 0.\n" );
			buffer.append( "Number of pruls to buy: 0\n" );
		} else {
			long p = ps.get( 0 ).profit;
			buffer.append( "Maximum profit is " ).append( p ).append( ".\n" );
			buffer.append( "Number of pruls to buy:" );

			int minBuys = ps.get( 0 ).pruls;
			int maxBuys = minBuys;
			for ( int i = 0, lim = ps.size(); i < lim; ++i ) {
				if ( ps.get( i ).profit == p ) {
					maxBuys = ps.get( i ).pruls;
				} else {
					break;
				}
			}

			for ( int pruls = minBuys; pruls <= maxBuys; ++pruls ) {
				buffer.append( ' ' ).append( pruls );
			}
			buffer.append( '\n' );
		}
	}

	private static class Profit implements Comparable<Profit> {
		private long profit;
		private int pruls;

		public Profit( long profit, int pruls ) {
			this.profit = profit;
			this.pruls = pruls;
		}

		@Override
		public int compareTo( Profit o ) {
			int pdif = (int) ( o.profit - profit );

			if ( pdif != 0 ) {
				return pdif;
			}

			return pruls - o.pruls;
		}

	}

	private static class Yard {
		private Queue<Integer> pruls = new LinkedList<Integer>();

		public boolean havePrul() {
			return !pruls.isEmpty();
		}

		public int buy() {
			return pruls.remove();
		}

		public int next() {
			return pruls.peek();
		}

		public void addPrul( int prul ) {
			pruls.add( prul );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
