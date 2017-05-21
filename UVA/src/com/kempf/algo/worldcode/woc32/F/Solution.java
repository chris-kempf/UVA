package com.kempf.algo.worldcode.woc32.F;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 1024 );
	private Set<String> ps = new HashSet<>();
	private Set<String> ts = new HashSet<>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		String S = reader.readln().trim();

		for ( int i = 0; i < N; ++i ) {
			getPals( S.substring( 0, i + 1 ) );
			buffer.append( ts.size() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void getPals( String s ) {
		for ( int i = 0, lim = s.length(); i < lim; ++i ) {
			pals( i, s );
		}

		ts();
	}

	private void ts() {
		StringBuilder buf = new StringBuilder( 1024 );

		for ( String s : ps ) {
			buf.setLength( 0 );
			for ( int i = 0, lim = s.length(); i < lim; ++i ) {
				buf.append( s.charAt( i ) );
				ts.add( buf.toString() );
			}
		}
	}

	private void pals( int s, String str ) {
		int N = str.length();
		StringBuilder buf = new StringBuilder( 1024 );
		buf.append( str.charAt( s ) );
		ps.add( buf.toString() );

		for ( int len = 1;; ++len ) {
			int start = s - len;
			int end = s + len;

			if ( start < 0 || end >= N ) {
				break;
			}

			if ( str.charAt( start ) == str.charAt( end ) ) {
				buf.insert( 0, str.charAt( start ) );
				buf.append( str.charAt( end ) );
				ps.add( buf.toString() );
			} else {
				break;
			}
		}

		buf.setLength( 0 );
		int left = s;
		int right = s + 1;
		while ( left >= 0 && right < N && str.charAt( left ) == str.charAt( right ) ) {
			buf.insert( 0, str.charAt( left ) );
			buf.append( str.charAt( right ) );
			--left;
			++right;
			ps.add( buf.toString() );
		}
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
