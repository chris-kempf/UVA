package com.kempf.uva11103;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final String VARS = "pqrst";
	private static final String BINS = "KACE";

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String wffComps;

		while ( true ) {
			wffComps = reader.next();

			if ( "0".equals( wffComps ) ) {
				break;
			}

			System.out.println( new WffManager( wffComps ).build() );
		}
	}

	private static class WffManager {
		private static final String NONE = "no WFF possible";

		private SymbolsOfType vars = new SymbolsOfType();
		private SymbolsOfType negs = new SymbolsOfType();
		private SymbolsOfType bins = new SymbolsOfType();

		public WffManager( String wff ) {
			for ( char ch : wff.toCharArray() ) {
				addSymbol( ch );
			}
		}

		public String build() {
			StringBuilder buffer = new StringBuilder( 128 );

			if ( !vars.haveMore() ) {
				return NONE;
			}

			buffer.append( vars.next() );
			while ( negs.haveMore() ) {
				buffer.insert( 0, negs.next() );
			}

			while ( true ) {
				if ( !vars.haveMore() ) {
					break;
				}

				if ( !bins.haveMore() ) {
					break;
				}

				buffer.insert( 0, bins.next() );
				buffer.append( vars.next() );
			}

			return buffer.toString();
		}

		public void addSymbol( char c ) {
			if ( VARS.indexOf( c ) != -1 ) {
				vars.add( c );
			} else if ( c == 'N' ) {
				negs.add( c );
			} else if ( BINS.indexOf( c ) != -1 ) {
				bins.add( c );
			}
		}
	}

	private static class SymbolsOfType {
		private int idx;
		private char[] comp = new char[ 100 ];

		public void add( char c ) {
			comp[idx++] = c;
		}

		public boolean haveMore() {
			return idx > 0;
		}

		public char next() {
			return comp[--idx];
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
