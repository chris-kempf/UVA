package com.kempf.uva384;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		SlurpyClassifier classy = new SlurpyClassifier();
		System.out.println( "SLURPYS OUTPUT" );

		for ( int i = 0; i < cases; ++i ) {
			String slurpy = reader.readln();

			if ( classy.isSlurpy( slurpy ) ) {
				System.out.println( "YES" );
			} else {
				System.out.println( "NO" );
			}
		}

		System.out.println( "END OF OUTPUT" );
	}

	private static class SlurpyClassifier {
		private int idx;
		private String candidate;
		private boolean badParse;

		public boolean isSlurpy( String candidate ) {
			idx = 0;
			this.candidate = candidate;
			badParse = false;

			parseSlimp();
			parseSlump();

			return !badParse && idx == candidate.length();
		}

		private void parseSlimp() {
			if ( next() != 'A' ) {
				badParse = true;
				return;
			}

			char peek = peek();
			if ( peek == 'H' ) {
				advance();
				return;
			} else if ( peek == 'B' ) {
				advance();
				parseSlimp();

				if ( next() != 'C' ) {
					badParse = true;
					return;
				}
			} else {
				parseSlump();

				if ( next() != 'C' ) {
					badParse = true;
					return;
				}
			}
		}

		private void parseSlump() {
			char next = next();

			if ( next != 'D' && next != 'E' ) {
				badParse = true;
				return;
			}

			while ( peek() == 'F' ) {
				advance();
			}

			next = peek();
			if ( next == 'G' ) {
				advance();
				return;
			} else {
				parseSlump();
			}
		}

		private void advance() {
			++idx;
		}

		private char peek() {
			char next = next();
			--idx;
			return next;
		}

		private char next() {
			if ( idx < candidate.length() ) {
				return candidate.charAt( idx++ );
			}

			return 0;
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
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
