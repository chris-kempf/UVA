package com.kempf.uva444;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String text;
		Cipher cipher = new Cipher();

		while ( ( text = reader.readln() ) != null ) {
			System.out.println( cipher.process( text ) );
		}
	}

	private static class Cipher {
		private static final String ALPHA = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz !,.:;?";
		private Map<String, Character> codeToChar = new HashMap<String, Character>();
		private Map<Character, String> charToCode = new HashMap<Character, String>();

		public Cipher() {
			init();
		}

		public String process( String text ) {
			if ( text.length() == 0 ) {
				return text;
			}
			
			if ( isCipher( text ) ) {
				return decode( text );
			} else {
				return encode( text );
			}
		}

		private boolean isCipher( String text ) {
			return Character.isDigit( text.charAt( 0 ) );
		}

		public String encode( String plain ) {
			StringBuilder buffer = new StringBuilder( 256 );
			char[] ps = plain.toCharArray();

			for ( int i = ps.length - 1; i >= 0; --i ) {
				buffer.append( charToCode.get( ps[i] ) );
			}

			return buffer.toString();
		}

		public String decode( String cipher ) {
			StringBuilder buffer = new StringBuilder( 256 );
			List<Character> cs = new ArrayList<Character>();

			int idx = 0;
			int limit = cipher.length();
			while ( idx < limit ) {
				String lookup = cipher.substring( idx, idx + 2 );
				Character encoded = codeToChar.get( lookup );

				if ( encoded != null ) {
					idx += 2;
					cs.add( encoded );
				} else {
					lookup = cipher.substring( idx, idx + 3 );
					idx += 3;
					cs.add( codeToChar.get( lookup ) );
				}
			}

			Collections.reverse( cs );
			for ( Character ch : cs ) {
				buffer.append( ch );
			}
			
			return buffer.toString();
		}

		private void init() {
			for ( char ch : ALPHA.toCharArray() ) {
				String ascii = String.valueOf( (int) ch );
				String reved = rev( ascii );

				codeToChar.put( reved, ch );
				charToCode.put( ch, reved );
			}
		}

		private String rev( String s ) {
			String rev = "";

			for ( int i = s.length() - 1; i >= 0; --i ) {
				rev += s.charAt( i );
			}

			return rev;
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
