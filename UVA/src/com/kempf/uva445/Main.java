package com.kempf.uva445;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringBuilder buffer = new StringBuilder( 256 );

		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();

			if ( input.isEmpty() ) {
				System.out.println();
				continue;
			}

			int num = 0;

			for ( char c : input.toCharArray() ) {
				if ( Character.isDigit( c ) ) {
					num += c - '0';
				} else if ( c == '!' ) {
					num = 0;
					System.out.println( buffer.toString() );
					buffer.setLength( 0 );
				} else {
					for ( int i = 0; i < num; ++i ) {
						if ( c != 'b' ) {
							buffer.append( c );
						} else {
							buffer.append( ' ' );
						}
					}

					num = 0;
				}
			}

			System.out.println( buffer.toString() );
			buffer.setLength( 0 );
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
	}

	private static int nextInt() throws IOException {
		int A = 0, x;
		boolean parsingNum = false;

		while ( true ) {
			x = br.read();

			if ( x >= 48 && x <= 57 ) {
				parsingNum = true;
				A *= 10;
				A += ( x - 48 );
			} else if ( parsingNum ) {
				return A;
			}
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
