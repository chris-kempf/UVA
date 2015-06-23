package com.kempf.uva12641;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 1024 );

		for ( int i = 0; i < cases; ++i ) {
			buffer.setLength( 0 );
			Dictionary dict = new Dictionary( reader.readln() );

			StringTokenizer toke = new StringTokenizer( reader.readln() );
			while ( toke.hasMoreTokens() ) {
				buffer.append( dict.getWord( toke.nextToken() ) ).append( ' ' );
			}

			System.out.println( buffer.toString().trim() );
		}
	}

	private static class Dictionary {
		private Map<WordKey, String> dict = new HashMap<WordKey, String>();

		public Dictionary( String words ) {
			init( words );
		}

		public String getWord( String scrambled ) {
			String word = dict.get( new WordKey( scrambled ) );

			if ( word == null ) {
				return scrambled;
			}

			return word;
		}

		private void init( String words ) {
			StringTokenizer toke = new StringTokenizer( words );

			while ( toke.hasMoreTokens() ) {
				String word = toke.nextToken();
				WordKey key = new WordKey( word );

				String exists = dict.get( key );
				if ( exists == null ) {
					dict.put( key, word );
				} else if ( word.compareTo( exists ) < 0 ) {
					dict.put( key, word );
				}
			}

		}

	}

	private static class WordKey {
		private char first;
		private char last;
		private int[] occs = new int[ 26 ];

		public WordKey( String word ) {
			first = word.charAt( 0 );
			last = word.charAt( word.length() - 1 );

			for ( char ch : word.toCharArray() ) {
				++occs[ch - 'a'];
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + first;
			result = prime * result + last;
			result = prime * result + Arrays.hashCode( occs );
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			WordKey other = (WordKey) obj;
			if ( first != other.first )
				return false;
			if ( last != other.last )
				return false;
			if ( !Arrays.equals( occs, other.occs ) )
				return false;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
