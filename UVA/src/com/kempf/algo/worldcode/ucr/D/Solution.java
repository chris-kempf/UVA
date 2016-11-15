package com.kempf.algo.worldcode.ucr.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			int T = reader.nextInt();

			long xor = 0;
			for ( int t = 0; t < T; ++t ) {
				int m = reader.nextInt();
				int k = reader.nextInt();

				xor ^= leaves( m, k );
			}

			if ( T == 1 ) {
				buffer.append( "BOB\n" );
				continue;
			}

			if ( xor == 0 ) {
				buffer.append( "BEN\n" );
			} else {
				buffer.append( "BOB\n" );
			}
		}

		System.out.print( buffer );
	}

	private long leaves( int m, int k ) {
		long nodes = 1;

		if ( nodes == m ) {
			return nodes;
		}

		nodes += ( 2 * k - 1 );

		if ( nodes >= m ) {
			return m - 1;
		}

		long adds = ( nodes - 1 ) * k;
		while ( nodes < m ) {
			long next = nodes + adds;

			if ( next > m ) {
				long unused = next - m;
				long leaves = adds - unused;

				long prev = adds / k;
				long full = leaves / k + leaves % k != 0 ? 1 : 0;
				return leaves + prev - full;
			} else if ( nodes + next == m ) {
				return next;
			}

			nodes += adds;
			adds *= k;
		}

		return 0;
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
		new Solution().solve();
	}

}
