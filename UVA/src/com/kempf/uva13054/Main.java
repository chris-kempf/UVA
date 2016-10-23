package com.kempf.uva13054;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 1; t <= T; ++t ) {
			int N = reader.nextInt();
			int door = reader.nextInt();
			int Ta = reader.nextInt();
			int Tb = reader.nextInt();

			int[] hs = new int[ 100 ];
			for ( int n = 0; n < N; ++n ) {
				++hs[reader.nextInt()];
			}

			int time = 0;
			if ( Ta * 2 > Tb ) {
				int left = 0;
				int right = 99;

				while ( left <= right ) {
					while ( left < 100 && hs[left] == 0 ) {
						++left;
					}
					while ( right >= 0 && hs[right] == 0 ) {
						--right;
					}

					if ( left == 100 || right == -1 ) {
						break;
					}

					if ( left + right < door ) {
						int hippos = Math.min( hs[left], hs[right] );

						if ( left == right ) {
							hippos /= 2;
						}

						time += hippos * Tb;
						hs[left] -= hippos;
						hs[right] -= hippos;

						if ( hs[left] == 0 ) {
							++left;
						} else {
							--right;
						}
					} else {
						--right;
					}
				}
			}

			for ( int i = 0; i < 100; ++i ) {
				time += hs[i] * Ta;
			}

			buffer.append( "Case " ).append( t ).append( ": " ).append( time ).append( '\n' );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
