package com.kempf.uva11223;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		MorseCodeDecoder decoder = new MorseCodeDecoder();

		for ( int i = 1; i <= cases; ++i ) {
			if ( i > 1 ) {
				System.out.println();
			}

			String mess = reader.readln();
			System.out.println( String.format( "Message #%d", i ) );
			System.out.println( decoder.decode( mess ) );
		}
	}

	private static class MorseCodeDecoder {
		private StringBuilder buffer = new StringBuilder( 2048 );
		private CodeManager code = new CodeManager();

		public String decode( String mess ) {
			buffer.setLength( 0 );
			int idx = 0;

			while ( !mess.isEmpty() ) {
				idx = mess.indexOf( ' ' );

				if ( idx == -1 ) {
					if ( !mess.isEmpty() ) {
						buffer.append( code.codeToDecode.get( mess + " " ) );
					}

					break;
				}

				++idx;
				String lexeme = mess.substring( 0, idx );
				mess = mess.substring( idx );

				String letter = code.codeToDecode.get( lexeme );
				buffer.append( letter == null ? " " : letter );
			}

			return buffer.toString();
		}
	}

	private static class CodeManager {
		private Map<String, String> codeToDecode = new HashMap<String, String>();

		public CodeManager() {
			init();
		}

		private void init() {
			codeToDecode.put( ".- ", "A" );
			codeToDecode.put( "-... ", "B" );
			codeToDecode.put( "-.-. ", "C" );
			codeToDecode.put( "-.. ", "D" );
			codeToDecode.put( ". ", "E" );
			codeToDecode.put( "..-. ", "F" );
			codeToDecode.put( "--. ", "G" );
			codeToDecode.put( ".... ", "H" );
			codeToDecode.put( ".. ", "I" );

			codeToDecode.put( ".--- ", "J" );
			codeToDecode.put( "-.- ", "K" );
			codeToDecode.put( ".-.. ", "L" );
			codeToDecode.put( "-- ", "M" );
			codeToDecode.put( "-. ", "N" );
			codeToDecode.put( "--- ", "O" );
			codeToDecode.put( ".--. ", "P" );
			codeToDecode.put( "--.- ", "Q" );
			codeToDecode.put( ".-. ", "R" );

			codeToDecode.put( "... ", "S" );
			codeToDecode.put( "- ", "T" );
			codeToDecode.put( "..- ", "U" );
			codeToDecode.put( "...- ", "V" );
			codeToDecode.put( ".-- ", "W" );
			codeToDecode.put( "-..- ", "X" );
			codeToDecode.put( "-.-- ", "Y" );
			codeToDecode.put( "--.. ", "Z" );
			codeToDecode.put( "----- ", "0" );

			codeToDecode.put( ".---- ", "1" );
			codeToDecode.put( "..--- ", "2" );
			codeToDecode.put( "...-- ", "3" );
			codeToDecode.put( "....- ", "4" );
			codeToDecode.put( "..... ", "5" );
			codeToDecode.put( "-.... ", "6" );
			codeToDecode.put( "--... ", "7" );
			codeToDecode.put( "---.. ", "8" );
			codeToDecode.put( "----. ", "9" );

			codeToDecode.put( ".-.-.- ", "." );
			codeToDecode.put( "--..-- ", "," );
			codeToDecode.put( "..--.. ", "?" );
			codeToDecode.put( ".----. ", "'" );
			codeToDecode.put( "-.-.-- ", "!" );
			codeToDecode.put( "-..-. ", "/" );
			codeToDecode.put( "-.--. ", "(" );
			codeToDecode.put( "-.--.- ", ")" );
			codeToDecode.put( ".-... ", "&" );

			codeToDecode.put( "---... ", ":" );
			codeToDecode.put( "-.-.-. ", ";" );
			codeToDecode.put( "-...- ", "=" );
			codeToDecode.put( ".-.-. ", "+" );
			codeToDecode.put( "-....- ", "-" );
			codeToDecode.put( "..--.- ", "_" );
			codeToDecode.put( ".-..-. ", "\"" );
			codeToDecode.put( ".--.-. ", "@" );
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
