package com.kempf.uva10324;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		int caseId = 1;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			input = input.trim();

			if ( input.isEmpty() ) {
				break;
			}

			int len = input.length();
			System.out.println( "Case " + caseId + ":" );
			int qs = Integer.parseInt( Main.readln().trim() );
			for ( int i = 0; i < qs; ++i ) {
				data = new StringTokenizer( Main.readln() );
				int start = Integer.parseInt( data.nextToken() );
				int end = Integer.parseInt( data.nextToken() );

				if ( start > end ) {
					int temp = start;
					start = end;
					end = temp;
				}
				
				if ( start == end ) {
					System.out.println( "Yes" );
				} else {
					if ( start >= len ) {
						System.out.println( "No" );
					} else {
						if ( end >= len ) {
							System.out.println( "No" );
						} else {
							char cur = input.charAt( start );
							char targ = cur == '1' ? '0' : '1';
							int nextTarg = input.indexOf( targ, start + 1 );

							if ( nextTarg == -1 || nextTarg > end ) {
								System.out.println( "Yes" );
							} else {
								System.out.println( "No" );
							}
						}
					}
				}
			}

			++caseId;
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
