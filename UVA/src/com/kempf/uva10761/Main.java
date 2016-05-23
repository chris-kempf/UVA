package com.kempf.uva10761;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int board = 1;

		addHeader();
		while ( true ) {
			String broken = reader.readln().toLowerCase();

			if ( "finish".equals( broken ) ) {
				break;
			}

			boolean[] b = busted( broken );
			boolean[] needed = new boolean[ 26 ];
			int lines = 0;

			while ( true ) {
				String next = reader.readln();

				if ( can( next.toLowerCase(), b ) ) {
					++lines;
					markNeccessary( next.toLowerCase(), needed );
				}

				if ( "END".equals( next ) ) {
					break;
				}
			}

			fmt( board++, lines, needed, b );
		}

		System.out.print( buffer );
	}

	private void fmt( int serial, int line, boolean[] needed, boolean[] b ) {
		buffer.append( "|   " );
		appendInt( serial );
		buffer.append( "    |" );
		buffer.append( "      " );
		appendInt( line );
		buffer.append( "       | " );

		int un = 0;
		for ( int i = 0; i < needed.length; ++i ) {
			if ( !needed[i] && !b[i] ) {
				++un;
				buffer.append( (char) ( i + 'a' ) );
			}
		}

		for ( ; un < 28; ++un ) {
			buffer.append( ' ' );
		}

		buffer.append( '|' );
		buffer.append( '\n' );
		bar();
	}

	private void appendInt( int n ) {
		String s = String.valueOf( n );
		if ( s.length() == 1 ) {
			buffer.append( "  " ).append( s );
		} else if ( s.length() == 2 ) {
			buffer.append( ' ' ).append( s );
		} else {
			buffer.append( s );
		}
	}

	private void markNeccessary( String line, boolean[] needed ) {
		for ( char c : line.toCharArray() ) {
			int key = c - 'a';

			if ( key >= 0 && key <= 25 ) {
				needed[key] = true;
			}
		}
	}

	private boolean can( String line, boolean[] busted ) {
		for ( char c : line.toCharArray() ) {
			int key = c - 'a';

			if ( key >= 0 && key <= 25 ) {
				if ( busted[key] ) {
					return false;
				}
			}
		}

		return true;
	}

	private boolean[] busted( String keys ) {
		boolean[] b = new boolean[ 26 ];

		for ( char c : keys.toCharArray() ) {
			b[c - 'a'] = true;
		}

		return b;
	}

	private void addHeader() {
		bar();
		buffer.append( "| Keyboard | # of printable | Additionally, the following |" ).append( '\n' );
		buffer.append( "|          |      lines     |  letter keys can be broken  |" ).append( '\n' );
		bar();
	}

	private void bar() {
		buffer.append( "+----------+----------------+-----------------------------+" ).append( '\n' );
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

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
