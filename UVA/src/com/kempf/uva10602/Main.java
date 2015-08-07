package com.kempf.uva10602;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 8096 );
		List<String> words = new ArrayList<String>();

		for ( int i = 0; i < cases; ++i ) {
			words.clear();
			int w = reader.nextInt();
			String first = reader.next();
			String last = first;
			int presses = last.length();

			for ( int j = 1; j < w; ++j ) {
				words.add( reader.next() );
			}

			WordComp comp = new WordComp( first );
			Collections.sort( words, comp );
			for ( String next : words ) {
				presses += cheapest( last, next );
				last = next;
			}

			buffer.append( presses ).append( '\n' );
			buffer.append( first ).append( '\n' );
			for ( String s : words ) {
				buffer.append( s ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private int cheapest( String last, String cur ) {
		int maxPress = cur.length();
		int copyCost = costWithVoice( last, cur );
		return Math.min( maxPress, copyCost );
	}

	private int costWithVoice( String last, String cur ) {
		return cur.length() - leadingSame( last, cur );
	}

	private static int leadingSame( String a, String b ) {
		int sameIdx = 0;
		int ll = a.length();
		int cl = b.length();
		int maxSame = Math.min( ll, cl );

		while ( sameIdx < maxSame && a.charAt( sameIdx ) == b.charAt( sameIdx ) ) {
			++sameIdx;
		}

		return sameIdx;
	}

	private static class WordComp implements Comparator<String> {
		private String first;

		public WordComp( String first ) {
			this.first = first;
		}

		@Override
		public int compare( String o1, String o2 ) {
			int s1 = leadingSame( o1, first );
			int s2 = leadingSame( o2, first );

			if ( s1 != s2 ) {
				return s2 - s1;
			}

			return o1.compareTo( o2 );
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
