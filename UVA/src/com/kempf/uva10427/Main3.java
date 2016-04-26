package com.kempf.uva10427;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main3 {
	private static int[] buckets;
	private static int[] lens;
	private static int[] leads;
	static {
		buckets = new int[ 10 ];
		lens = new int[ 10 ];
		leads = new int[ 10 ];

		int digits = 9;
		int lead = 1;
		for ( int i = 1; i < 10; ++i ) {
			lens[i] = i;
			leads[i] = lead;
			buckets[i] = buckets[i - 1] + digits * i;
			digits *= 10;
			lead *= 10;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			if ( N < 10 ) {
				buffer.append( N ).append( '\n' );
			} else {
				for ( int i = 1; i < buckets.length; ++i ) {
					if ( N <= buckets[i] ) {
						if ( N == buckets[i] ) {
							buffer.append( 1 ).append( '\n' );
						} else {
							int digitsLeft = N - buckets[i - 1] - 1;
							int num = digitsLeft / lens[i] + leads[i];
							int idx = digitsLeft % lens[i];

							String numstr = String.valueOf( num );
							buffer.append( numstr.charAt( idx ) ).append( '\n' );
						}
						break;
					}
				}
			}
		}

		System.out.print( buffer );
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
		new Main3().solve();
	}

}
