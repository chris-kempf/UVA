package com.kempf.uva642;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		List<Word> words = loadDict( reader );
		Collections.sort( words );

		String word;
		while ( !( word = reader.next() ).equals( "XXXXXX" ) ) {
			boolean matchedOne = false;
			Word cur = new Word( word );

			for ( Word w : words ) {
				if ( w.equals( cur ) ) {
					System.out.println( w.word );
					matchedOne = true;
				}
			}

			if ( !matchedOne ) {
				System.out.println( "NOT A VALID WORD" );
			}

			System.out.println( "******" );
		}
	}

	private List<Word> loadDict( InputReader reader ) {
		List<Word> words = new ArrayList<Word>();

		String word;
		while ( !( word = reader.next() ).equals( "XXXXXX" ) ) {
			words.add( new Word( word ) );
		}

		return words;
	}

	private static class Word implements Comparable<Word> {
		private char[] lets = new char[ 26 ];
		private String word;

		public Word( String word ) {
			this.word = word;

			for ( char ch : word.toCharArray() ) {
				++lets[ch - 'a'];
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( lets );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj ) {
				return true;
			}
			if ( obj == null ) {
				return false;
			}
			if ( getClass() != obj.getClass() ) {
				return false;
			}
			Word other = (Word) obj;
			if ( !Arrays.equals( lets, other.lets ) ) {
				return false;
			}
			return true;
		}

		@Override
		public int compareTo( Word o ) {
			return word.compareTo( o.word );
		}

	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
