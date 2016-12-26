package com.kempf.algo.worldcode.week27.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution3 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			int N = reader.nextInt();
			int[] ns = new int[ N ];

			for ( int n = 0; n < N; ++n ) {
				ns[n] = reader.nextInt();
			}

			boolean[] zs = new boolean[ N ];
			boolean done = false;
			boolean firstPlaying = true;
			boolean won = true;
			boolean first = true;

			while ( !done ) {
				if ( first ) {
					zs[0] = true;
					firstPlaying = !firstPlaying;
					first = false;
					continue;
				}
				
				int nimber = nimber( ns );

				if ( nimber == 0 ) {
					boolean useZ = false;

					for ( int z = 0; z < N; ++z ) {
						if ( !zs[z] && ns[z] > 0 ) {
							zs[z] = true;
							useZ = true;
							break;
						}
					}

					if ( !useZ ) {
						won = !firstPlaying;
						done = true;
					}
				} else {
					for ( int n = 0; n < N; ++n ) {
						int xor = nimber ^ ns[n];

						if ( xor <= ns[n] ) {
							ns[n] = xor;
							break;
						}
					}
				}

				firstPlaying = !firstPlaying;
			}

			buffer.append( won ? 'W' : 'L' ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int nimber( int[] ns ) {
		int xor = 0;

		for ( int n : ns ) {
			xor ^= n;
		}

		return xor;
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
		new Solution3().solve();
	}

}
