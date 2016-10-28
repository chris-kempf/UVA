package com.kempf.uva12834;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		List<Long> profit = new ArrayList<Long>();

		for ( int t = 1; t <= T; ++t ) {
			int N = reader.nextInt();
			int K = reader.nextInt();
			profit.clear();

			long[] boss = new long[ N ];
			for ( int i = 0; i < N; ++i ) {
				boss[i] = reader.nextInt();
			}

			for ( int i = 0; i < N; ++i ) {
				profit.add( reader.nextInt() - boss[i] );
			}

			Collections.sort( profit );
			long total = 0;

			for ( int i = 0; i < N; ++i ) {
				long next = profit.get( i );

				if ( next < 0 && K > 0 ) {
					--K;
					continue;
				} else {
					total += next;
				}
			}

			buffer.append( "Case " ).append( t ).append( ": " ).append( total > 0 ? total : "No Profit" ).append( '\n' );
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
