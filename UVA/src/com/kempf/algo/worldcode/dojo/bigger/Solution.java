package com.kempf.algo.worldcode.dojo.bigger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		List<String> all = new ArrayList<String>();

		for ( int t = 0; t < T; ++t ) {
			char[] cs = reader.readln().trim().toCharArray();
			all.clear();

			for ( int i = 1; i < cs.length; ++i ) {
				if ( cs[i] > cs[i - 1] ) {
					swap( cs, i, i - 1 );
					all.add( new String( cs ) );
					swap( cs, i, i - 1 );
				}
			}

			Collections.sort( all );
			if ( all.isEmpty() ) {
				buffer.append( "no answer\n" );
			} else {
				buffer.append( all.get( 0 ) ).append( '\n' );
			}
		}
		
		System.out.print( buffer );
	}

	private void swap( char[] a, int i, int j ) {
		char t = a[i];
		a[i] = a[j];
		a[j] = t;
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
