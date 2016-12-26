package com.kempf.algo.worldcode.week27.G;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution3 {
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
		List<String> sufs = suffixes( s );
		int ans = sufs.get( 0 ).length();

		for ( int i = 1, lim = sufs.size(); i < lim; ++i ) {
			String prev = sufs.get( i - 1 );
			String cur = sufs.get( i );

			ans += cur.length() - lcp( prev, cur );
		}

		return ans;
	}

	private int lcp( String a, String b ) {
		int lim = Math.min( a.length(), b.length() );

		for ( int i = 0; i < lim; ++i ) {
			if ( a.charAt( i ) != b.charAt( i ) ) {
				return i;
			}
		}

		return lim;
	}

	private List<String> suffixes( String s ) {
		Set<String> suf = new HashSet<String>();

		for ( int i = 0, lim = s.length(); i < lim; ++i ) {
			suf.add( s.substring( i ) );
		}

		List<String> sufl = new ArrayList<String>( suf );
		Collections.sort( sufl );
		return sufl;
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
