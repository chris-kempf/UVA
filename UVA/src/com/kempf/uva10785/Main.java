package com.kempf.uva10785;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 8096 );
		StringBuilder wordBuffer = new StringBuilder( 211 );
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();

		for ( int i = 1; i <= N; ++i ) {
			int len = reader.nextInt();
			char[] vs = new char[ len / 2 + len % 2 ];
			char[] cs = new char[ len / 2 ];
			int vidx = 0;
			int cidx = 0;

			buffer.append( "Case " ).append( i ).append( ": " );
			Namer namer = new Namer();

			for ( int j = 0; j < len; ++j ) {
				if ( j % 2 == 0 ) {
					vs[vidx++] = namer.nextVowel();
				} else {
					cs[cidx++] = namer.nextChar();
				}
			}

			buffer.append( buildName( len, vs, cs, wordBuffer ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private String buildName( int len, char[] vs, char[] cs, StringBuilder wordBuffer ) {
		wordBuffer.setLength( 0 );
		Arrays.sort( vs );
		Arrays.sort( cs );
		int vidx = 0;
		int cidx = 0;

		for ( int i = 0; i < len; ++i ) {
			if ( i % 2 == 0 ) {
				wordBuffer.append( vs[vidx++] );
			} else {
				wordBuffer.append( cs[cidx++] );
			}
		}

		return wordBuffer.toString();
	}

	private static class Namer {
		private int[] vcount = new int[ 5 ];
		private int[] ccount = new int[ 21 ];
		private char[] vs = "AUEOI".toCharArray();
		private char[] cs = "JSBKTCLDMVNWFXGPYHQZR".toCharArray();
		private int vidx;
		private int cidx;

		public char nextVowel() {
			if ( vcount[vidx] == 21 ) {
				++vidx;
			}

			++vcount[vidx];
			return vs[vidx];
		}

		public char nextChar() {
			if ( ccount[cidx] == 5 ) {
				++cidx;
			}

			++ccount[cidx];
			return cs[cidx];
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
