package com.kempf.uva1590;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int[] masks = new int[] { 128, 64, 32, 16, 8, 4, 2, 1 };
	private StringBuilder aux = new StringBuilder( 32 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int numAdd = 0;

		while ( ( numAdd = reader.nextInt() ) != -1 ) {
			String pref = nextAdd( reader );

			for ( int i = 1; i < numAdd; ++i ) {
				pref = longestCommonPrefix( pref, nextAdd( reader ) );
			}

			defineNetwork( pref );
		}

		System.out.print( buffer );
	}

	private void defineNetwork( String pref ) {
		output( pad( pref, '0' ) );

		aux.setLength( 0 );
		for ( int i = 0, lim = pref.length(); i < lim; ++i ) {
			aux.append( '1' );
		}

		output( pad( aux.toString(), '0' ) );
	}

	private void output( String ip ) {
		for ( int i = 0; i < 4; ++i ) {
			buffer.append( Integer.parseInt( ip.substring( i * 8, ( i + 1 ) * 8 ), 2 ) );

			if ( i != 3 ) {
				buffer.append( '.' );
			}
		}

		buffer.append( '\n' );
	}

	private String pad( String seed, char pad ) {
		aux.setLength( 0 );
		aux.append( seed );

		while ( aux.length() < 32 ) {
			aux.append( pad );
		}

		return aux.toString();
	}

	private String longestCommonPrefix( String cur, String b ) {
		int i = 0;

		for ( int lim = Math.min( cur.length(), b.length() ); i < lim; ++i ) {
			if ( cur.charAt( i ) != b.charAt( i ) ) {
				break;
			}
		}

		return cur.substring( 0, i );
	}

	private String nextAdd( InputReader reader ) {
		String next = reader.next();
		aux.setLength( 0 );

		for ( String s : next.split( "\\." ) ) {
			appendBin( s );
		}

		return aux.toString();
	}

	private void appendBin( String b ) {
		int num = Integer.parseInt( b );

		for ( int i = 0; i < masks.length; ++i ) {
			if ( ( num & masks[i] ) == masks[i] ) {
				aux.append( '1' );
			} else {
				aux.append( '0' );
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
