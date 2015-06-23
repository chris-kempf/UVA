package com.kempf.uva245;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String line;
		StringBuilder uncompressed = new StringBuilder( 8096 );
		MessageExpander expander = new MessageExpander();

		while ( !( ( line = reader.readln() ).equals( "0" ) ) ) {
			expander.expandLine( line, uncompressed );
		}

		System.out.print( uncompressed );
	}

	private static class MessageExpander {
		private boolean parsingNum;
		private boolean parsingWord;
		private LinkedList<String> words = new LinkedList<String>();
		private StringBuilder parseBuffer = new StringBuilder( 256 );

		public void expandLine( String line, StringBuilder uncompressed ) {
			for ( char ch : line.toCharArray() ) {
				if ( Character.isDigit( ch ) ) {
					parsingNum = true;
					parseBuffer.append( ch );
				} else if ( Character.isAlphabetic( ch ) ) {
					parsingWord = true;
					parseBuffer.append( ch );
				} else {
					process( uncompressed );
					uncompressed.append( ch );
				}
			}

			process( uncompressed );
			uncompressed.append( '\n' );
		}

		private void process( StringBuilder uncompressed ) {
			if ( parsingNum ) {
				int idx = Integer.parseInt( parseBuffer.toString() );
				String word = words.get( idx - 1 );
				words.remove( idx - 1 );
				words.addFirst( word );
				uncompressed.append( word );
			} else if ( parsingWord ) {
				String word = parseBuffer.toString();
				uncompressed.append( word );
				words.addFirst( word );
			}

			parseBuffer.setLength( 0 );
			parsingWord = false;
			parsingNum = false;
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
