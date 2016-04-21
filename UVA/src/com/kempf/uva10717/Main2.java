package com.kempf.uva10717;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int coins = reader.nextInt();
			int tables = reader.nextInt();

			if ( coins == 0 && tables == 0 ) {
				break;
			}

			List<Coin> cs = new ArrayList<Coin>();
			for ( int i = 0; i < coins; ++i ) {
				cs.add( new Coin( reader.nextInt() ) );
			}

			for ( int t = 0; t < tables; ++t ) {
				int height = reader.nextInt();
				List<Leg> legs = new ArrayList<Leg>();
				for ( Coin c : cs ) {
					legs.add( c.leg( height ) );
				}

				Collections.sort( legs, new LegComparator( height ) );
				int smallest = height;
				int greatest = height;

				for ( int i = 0; i < 4; ++i ) {
					if ( legs.get( i ).low < greatest ) {
						greatest = legs.get( i ).low;
					}

					if ( legs.get( i ).high > smallest ) {
						smallest = legs.get( i ).high;
					}
				}

				buffer.append( greatest ).append( ' ' ).append( smallest ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private static class Coin {
		private int millis;

		public Coin( int millis ) {
			this.millis = millis;
		}

		public Leg leg( int height ) {
			int used = height / millis;
			return new Leg( used * millis, height % millis != 0 ? ( used + 1 ) * millis : used * millis );
		}
	}

	private static class Leg {
		private int low;
		private int high;

		public Leg( int low, int high ) {
			this.high = high;
			this.low = low;
		}

		public int closest( int height ) {
			if ( Math.abs( height - high ) < Math.abs( height - low ) ) {
				return high;
			} else {
				return low;
			}
		}
	}

	private static class LegComparator implements Comparator<Leg> {
		private int height;

		public LegComparator( int height ) {
			this.height = height;
		}

		@Override
		public int compare( Leg o1, Leg o2 ) {
			return o1.closest( height ) - o2.closest( height );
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
		new Main2().solve();
	}

}
