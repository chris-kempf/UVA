package com.kempf.algo.worldcode.dojo.ana;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			char[] ana = reader.readln().trim().toCharArray();

			if ( ana.length % 2 != 0 ) {
				buffer.append( "-1\n" );
			} else {
				int[] ct1 = ct( ana, 0, ana.length / 2 );
				int[] ct2 = ct( ana, ana.length / 2, ana.length );

				int changes = 0;
				for ( int i = 0; i < 26; ++i ) {
					changes += Math.abs( ct1[i] - ct2[i] );
				}

				buffer.append( changes / 2 ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private int[] ct( char[] a, int sidx, int eidx ) {
		int[] cts = new int[ 26 ];

		for ( int i = sidx; i < eidx; ++i ) {
			++cts[a[i] - 'a'];
		}

		return cts;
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
