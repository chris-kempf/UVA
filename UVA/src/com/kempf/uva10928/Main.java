package com.kempf.uva10928;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String pow;
		StringBuilder ansBuffer = new StringBuilder( 16384 );

		while ( ( pow = reader.readln() ) != null ) {
			if ( pow.charAt( 0 ) == '.' ) {
				break;
			}

			char[] cs = pow.toCharArray();
			int len = pow.length();
			int limit = len / 2;
			boolean found = false;

			for ( int i = 1; i <= limit; ++i ) {
				if ( len % i == 0 ) {
					if ( isPow( cs, i ) ) {
						ansBuffer.append( len / i ).append( '\n' );
						found = true;
						break;
					}
				}
			}

			if ( !found ) {
				ansBuffer.append( "1\n" );
			}
		}

		System.out.print( ansBuffer );
	}

	private boolean isPow( char[] pow, int cycle ) {
		for ( int i = 0; i < pow.length; ++i ) {
			if ( pow[i] != pow[i % cycle] ) {
				return false;
			}
		}

		return true;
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
