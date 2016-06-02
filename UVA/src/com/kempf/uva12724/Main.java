package com.kempf.uva12724;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			buffer.append( "Case #" ).append( i ).append( ":\n" );
			int w = reader.nextInt();
			int lines = reader.nextInt();

			Words ws = new Words( reader.readln() );

			for ( int j = 0; j < lines; ++j ) {
				String[] garb = reader.readln().trim().split( "\\s+" );

				for ( int k = 0; k < garb.length; ++k ) {
					buffer.append( ws.decipher( garb[k] ) );

					if ( k < garb.length - 1 ) {
						buffer.append( ' ' );
					}
				}

				buffer.append( '\n' );
			}
		}
		System.out.print( buffer );
	}

	private static class Words {
		private Map<Integer, List<Word>> lenToWord = new HashMap<Integer, List<Word>>();

		public Words( String s ) {
			String[] ws = s.trim().split( "\\s+" );

			for ( String w : ws ) {
				int len = w.length();
				List<Word> wl = lenToWord.get( len );

				if ( wl == null ) {
					wl = new ArrayList<Word>();
					lenToWord.put( len, wl );
				}

				wl.add( new Word( w ) );
			}
		}

		public String decipher( String w ) {
			Word target = new Word( w );
			List<Word> wl = lenToWord.get( w.length() );

			for ( Word word : wl ) {
				if ( word.equals( target ) ) {
					return word.word;
				}
			}

			return "";
		}
	}

	private static class Word {
		private String word;
		private int[] ct;

		public Word( String word ) {
			this.word = word;
			ct = new int[ 26 ];

			for ( char c : word.toCharArray() ) {
				++ct[c - 'a'];
			}
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + Arrays.hashCode( ct );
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
			Word other = (Word) obj;
			if ( !Arrays.equals( ct, other.ct ) )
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
		new Main().solve();
	}

}
