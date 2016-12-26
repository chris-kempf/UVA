package com.kempf.algo.worldcode.week27.G;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int Q = reader.nextInt();
		String s = reader.readln().trim();

		for ( int q = 0; q < Q; ++q ) {
			buffer.append( subs( s.substring( reader.nextInt(), reader.nextInt() + 1 ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int subs( String s ) {
		Set<String> subs = new HashSet<String>();
		int len = s.length();

		for ( int l = 1; l <= len; ++l ) {
			for ( int st = 0; st < len; ++st ) {
				if ( st + l <= len ) {
					subs.add( s.substring( st, st + l ) );
				}
			}
		}

		return subs.size();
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
		new Solution2().solve();
	}

}
