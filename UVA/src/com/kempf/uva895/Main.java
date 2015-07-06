package com.kempf.uva895;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<Word> dict = loadDictionary( reader );

		String let;
		while ( !( let = reader.readln() ).equals( "#" ) ) {
			Word cur = new Word( let );
			int words = 0;

			for ( Word word : dict ) {
				if ( cur.canMakeWord( word ) ) {
					++words;
				}
			}

			System.out.println( words );
		}
	}

	private List<Word> loadDictionary( InputReader reader ) {
		List<Word> dict = new ArrayList<Word>();

		String word;
		while ( !( word = reader.next() ).equals( "#" ) ) {
			dict.add( new Word( word ) );
		}

		return dict;
	}

	private static class Word {
		private byte[] occ = new byte[ 26 ];

		public Word( String word ) {
			for ( char ch : word.toCharArray() ) {
				if ( ch != ' ' ) {
					++occ[ch - 'a'];
				}
			}
		}

		public boolean canMakeWord( Word other ) {
			for ( int i = 0; i < occ.length; ++i ) {
				if ( other.occ[i] > occ[i] ) {
					return false;
				}
			}

			return true;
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
