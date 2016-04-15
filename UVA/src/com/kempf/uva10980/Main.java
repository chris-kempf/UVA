package com.kempf.uva10980;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<Deal> deals = new ArrayList<Deal>();
		int serial = 1;

		while ( true ) {
			double perUnit = reader.nextDouble();

			if ( perUnit < 0.0 ) {
				break;
			}

			buffer.append( "Case " ).append( serial++ ).append( ":\n" );
			deals.clear();
			deals.add( new Deal( 1, (int) ( Math.round( perUnit * 100 ) ) ) );
			int numDeals = reader.nextInt();
			for ( int i = 0; i < numDeals; ++i ) {
				deals.add( new Deal( reader.nextInt(), (int) ( Math.round( reader.nextDouble() * 100 ) ) ) );
			}

			String[] unitsNeeded = reader.readln().split( "\\s+" );
			for ( String need : unitsNeeded ) {
				int units = Integer.parseInt( need );
				int[] bestCosts = new int[ units + 1 ];

				for ( int u = 1; u <= units; ++u ) {
					int best = Integer.MAX_VALUE;

					for ( Deal deal : deals ) {
						int cost = deal.costForN( u );

						if ( cost < best ) {
							best = cost;
						}
					}

					for ( int i = 1; i < u; ++i ) {
						int j = u - i;

						if ( bestCosts[i] + bestCosts[j] < best ) {
							best = bestCosts[i] + bestCosts[j];
						}
					}
					bestCosts[u] = best;
				}

				int cost = bestCosts[units];
				int dollars = cost / 100;
				int cents = cost % 100;

				buffer.append( String.format( "Buy %d for $%d.%02d%n", units, dollars, cents ) );
			}
		}

		System.out.print( buffer );
	}

	private static class Deal {
		private int price;
		private int units;

		public Deal( int units, int price ) {
			this.units = units;
			this.price = price;
		}

		public int costForN( int target ) {
			int cost = 0;
			int units = 0;

			while ( units < target ) {
				cost += price;
				units += this.units;
			}

			return cost;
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
