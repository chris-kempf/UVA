package com.kempf.uva630;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		int cases = Integer.parseInt( Main.readln().trim() );
		
		for ( int i = 0; i < cases; ++i ) {
			Main.readln();

			if ( i > 0 ) {
				System.out.println();
			}

			List<Word> words = loadDict( Integer.parseInt( Main.readln().trim() ) );
			String word;

			StringBuilder buffer = new StringBuilder( 1024 );

			while ( !( word = Main.readln() ).equals( "END" ) ) {
				buffer.append( String.format( "Anagrams for: %s", word ) ).append( '\n' );
				int count = 1;
				Word cur = new Word( word );

				for ( Word w : words ) {
					if ( w.equals( cur ) ) {
						buffer.append( String.format( "%3d) %s", count, w.word ) ).append( '\n' );
						++count;
					}
				}

				if ( count == 1 ) {
					buffer.append( String.format( "No anagrams for: %s", word ) ).append( '\n' );
				}
			}

			System.out.print( buffer );
		}
	}

	private List<Word> loadDict( int num ) throws IOException {
		List<Word> words = new ArrayList<Word>();

		for ( int i = 0; i < num; ++i ) {
			words.add( new Word( Main.readln() ) );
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

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
