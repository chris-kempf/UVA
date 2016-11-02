package com.kempf.uva12879;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int settings = reader.nextInt();

			if ( settings == -1 ) {
				break;
			}

			Set<Integer> set = new HashSet<Integer>();
			boolean[] S = new boolean[ 200001 ];
			for ( int s = 0; s < settings; ++s ) {
				int next = reader.nextInt();
				set.add( next );
				S[next] = true;
			}

			int idx = 0;
			int[] pos = new int[ set.size() ];
			for ( int s : set ) {
				pos[idx++] = s;
			}
			Arrays.sort( pos );

			int H = reader.nextInt();
			int reachable = 0;
			for ( int h = 0; h < H; ++h ) {
				int d = reader.nextInt();
				if ( S[d] ) {
					++reachable;
					continue;
				}

				for ( int s = 0; s < pos.length; ++s ) {
					int need = d - pos[s];

					if ( need == 0 ) {
						++reachable;
						break;
					}

					if ( need < 0 ) {
						break;
					}

					if ( S[need] ) {
						++reachable;
						break;
					}
				}
			}

			buffer.append( reachable ).append( '\n' );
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
