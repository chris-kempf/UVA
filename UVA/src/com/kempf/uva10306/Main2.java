package com.kempf.uva10306;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main2 {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int coins = reader.nextInt();
			int mod = reader.nextInt();

			int[] d1 = new int[ coins ];
			int[] d2 = new int[ coins ];
			for ( int j = 0; j < coins; ++j ) {
				d1[j] = reader.nextInt();
				d2[j] = reader.nextInt();
			}

			int[] m1s = minCoins( d1 );
			int[] m2s = minCoins( d2 );
			int target = mod * mod;
			int best = Integer.MAX_VALUE;

			for ( int j = 0; j <= 300; ++j ) {
				for ( int k = 0; k <= 300; ++k ) {
					if ( ( j * j + k * k ) == target ) {
						int pos = Integer.MAX_VALUE;

						if ( j == 0 && m2s[k] > 0 ) {
							pos = m2s[k];
						} else if ( k == 0 && m1s[j] > 0 ) {
							pos = m1s[j];
						} else if ( m1s[j] > 0 && m2s[k] > 0 ) {
							pos = m1s[j] + m2s[k];
						}
						
						if ( pos > 0 && pos < best ) {
							best = pos;
						}
					}
				}
			}

			if ( best == Integer.MAX_VALUE ) {
				buffer.append( "not possible\n" );
			} else {
				buffer.append( best ).append( '\n' );
			}
		}
		System.out.print( buffer );
	}

	private int[] minCoins( int[] ds ) {
		int[] cs = new int[ 301 ];

		for ( int target = 1; target <= 300; ++target ) {
			int best = Integer.MAX_VALUE;

			for ( int d : ds ) {
				if ( d > 0 && target - d >= 0 ) {
					if ( target - d == 0 ) {
						best = 1;
					} else if ( cs[target - d] > 0 ) {
						best = Math.min( best, cs[target - d] + 1 );
					}
				}
			}

			cs[target] = best == Integer.MAX_VALUE ? 0 : best;
		}

		return cs;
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
