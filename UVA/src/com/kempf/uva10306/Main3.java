package com.kempf.uva10306;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main3 {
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

			int[][] cs = minCoins( d1, d2, mod );
			int target = mod * mod;
			int best = Integer.MAX_VALUE;
			for ( int j = 0; j <= 300; ++j ) {
				for ( int k = 0; k <= 300; ++k ) {
					if ( ( j * j + k * k ) == target ) {
						if ( cs[j][k] > 0 ) {
							best = Math.min( best, cs[j][k] );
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

	private int[][] minCoins( int[] d1, int[] d2, int mod ) {
		int[][] cs = new int[ mod + 1 ][ mod + 1 ];
		cs[0][0] = 0;

		for ( int x = 0; x <= mod; ++x ) {
			for ( int y = 0; y <= mod; ++y ) {
				int best = Integer.MAX_VALUE;

				for ( int di = 0; di < d1.length; ++di ) {
					if ( x - d1[di] < 0 || y - d2[di] < 0 ) {
						continue;
					} else if ( x - d1[di] == 0 || y - d2[di] == 0 || ( x - d1[di] > 0 && y - d2[di] > 0 ) ) {
						if ( x - d1[di] == 0 || y - d2[di] == 0 || cs[x - d1[di]][y - d2[di]] > 0 ) {
							best = Math.min( best, cs[x - d1[di]][y - d2[di]] + 1 );
						}
					}
				}

				if ( best != Integer.MAX_VALUE ) {
					cs[x][y] = best;
				}
			}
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
		new Main3().solve();
	}

}
