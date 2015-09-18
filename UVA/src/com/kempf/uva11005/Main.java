package com.kempf.uva11005;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int cases = reader.nextInt();
		int[] cost = new int[ 36 ];
		int[] baseCosts = new int[ 37 ];

		for ( int i = 1; i <= cases; ++i ) {
			if ( i > 1 ) {
				buffer.append( '\n' );
			}
			buffer.append( "Case " ).append( i ).append( ":\n" );

			for ( int j = 0; j < 36; ++j ) {
				cost[j] = reader.nextInt();
			}

			int nums = reader.nextInt();
			for ( int k = 0; k < nums; ++k ) {
				int num = reader.nextInt();
				price( cost, num, baseCosts );

				int minCost = min( baseCosts );
				buffer.append( "Cheapest base(s) for number " ).append( num ).append( ":" );

				for ( int b = 2; b <= 36; ++b ) {
					if ( baseCosts[b] == minCost ) {
						buffer.append( ' ' ).append( b );
					}
				}
				buffer.append( '\n' );
			}
		}
		
		System.out.print( buffer );
	}

	private int min( int[] arr ) {
		int min = arr[2];

		for ( int i = 3; i < arr.length; ++i ) {
			if ( arr[i] < min ) {
				min = arr[i];
			}
		}

		return min;
	}

	private void price( int[] numeralCost, int num, int[] baseCosts ) {
		for ( int base = 2; base <= 36; ++base ) {
			int n = num;
			int nc = 0;

			while ( n > 0 ) {
				int numeral = n % base;
				nc += numeralCost[numeral];
				n /= base;
			}

			baseCosts[base] = nc;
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
