package com.kempf.uva10602;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Copy_2_of_Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );

		for ( int i = 0; i < cases; ++i ) {
			int w = reader.nextInt();
			String[] words = new String[ w - 1 ];
			String first = reader.next();
			String last = first;
			int presses = last.length();

			for ( int j = 1; j < w; ++j ) {
				words[j - 1] = reader.next();
			}

			Arrays.sort( words );
			for ( int j = 0; j < words.length; ++j ) {
				int maxPress = words[j].length();
				int copyCost = voice( last, words[j] );
				presses += Math.min( maxPress, copyCost );
				last = words[j];
			}

			buffer.append( presses ).append( '\n' );
			buffer.append( first ).append( '\n' );
			for ( String s : words ) {
				buffer.append( s ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private int voice( String last, String cur ) {
		int sameIdx = 0;
		int ll = last.length();
		int cl = cur.length();
		int maxSame = Math.min( ll, cl );

		while ( sameIdx < maxSame && last.charAt( sameIdx ) == cur.charAt( sameIdx ) ) {
			++sameIdx;
		}

		if ( ll < cl ) {
			return ll - sameIdx + cl - ll;
		} else {
			return ll - sameIdx + ll - cl;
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
		Copy_2_of_Main solver = new Copy_2_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
