package com.kempf.uva10508;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringBuilder buffer = new StringBuilder( 16384 );
		InputReader reader = new InputReader( System.in );
		List<String> words = new ArrayList<String>();

		while ( true ) {
			int numWords = reader.nextInt();
			int letters = reader.nextInt();

			if ( numWords == -1 ) {
				break;
			}

			words.clear();
			String first = reader.readln();
			String last = reader.readln();

			for ( int i = 0; i < numWords - 2; ++i ) {
				words.add( reader.readln() );
			}

			process( first, last, words, buffer, letters );
		}

		System.out.print( buffer );
	}

	private void process( String first, String last, List<String> words, StringBuilder buffer, int len ) {
		String cur = first;
		buffer.append( first ).append( '\n' );

		while ( true ) {
			if ( dist( cur, last, len ) == 1 ) {
				break;
			}

			for ( String word : words ) {
				if ( dist( cur, word, len ) == 1 ) {
					buffer.append( word ).append( '\n' );
					cur = word;
					words.remove( cur );
					break;
				}
			}
		}

		buffer.append( last ).append( '\n' );
	}

	private int dist( String a, String b, int len ) {
		int dif = 0;

		for ( int i = 0; i < len; ++i ) {
			if ( a.charAt( i ) != b.charAt( i ) ) {
				++dif;
			}
		}

		return dif;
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
