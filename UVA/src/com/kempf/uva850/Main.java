package com.kempf.uva850;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final char[] PLAIN = "the quick brown fox jumps over the lazy dog".toCharArray();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		reader.readln();
		List<String> ciphertexts = new ArrayList<String>();
		StringBuilder buffer = new StringBuilder( 8192 );

		for ( int i = 0; i < cases; ++i ) {
			ciphertexts.clear();

			if ( i > 0 ) {
				buffer.append( '\n' );
			}

			while ( true ) {
				String line = reader.readln();

				if ( line == null || line.isEmpty() ) {
					breakCipher( ciphertexts, buffer );
					break;
				} else {
					ciphertexts.add( line );
				}
			}
		}

		System.out.print( buffer );
	}

	private void breakCipher( List<String> ciphertexts, StringBuilder buffer ) {
		char[] code = getCode( ciphertexts );

		if ( code == null ) {
			buffer.append( "No solution." ).append( '\n' );
		} else {
			for ( String cipher : ciphertexts ) {
				for ( int i = 0, limit = cipher.length(); i < limit; ++i ) {
					char cchar = cipher.charAt( i );

					if ( cchar == ' ' ) {
						buffer.append( cchar );
					} else {
						buffer.append( code[cipher.charAt( i ) - 'a'] );
					}
				}

				buffer.append( '\n' );
			}
		}
	}

	private char[] getCode( List<String> ciphertexts ) {
		for ( String cipher : ciphertexts ) {
			if ( cipher.length() == PLAIN.length ) {
				char[] code = code( cipher );

				if ( code != null ) {
					return code;
				}
			}
		}

		return null;
	}

	private char[] code( String ciphertext ) {
		char[] code = new char[ 26 ];

		for ( int i = 0; i < PLAIN.length; ++i ) {
			char plain = PLAIN[i];
			char cipher = ciphertext.charAt( i );

			if ( plain == ' ' && cipher != ' ' || plain != ' ' && cipher == ' ' ) {
				return null;
			}

			if ( cipher != ' ' ) {
				if ( code[cipher - 'a'] != 0 && code[cipher - 'a'] != plain ) {
					return null;
				}

				code[cipher - 'a'] = plain;
			}
		}

		for ( char c : code ) {
			if ( c == 0 ) {
				return null;
			}
		}
		return code;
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
