package com.kempf.uva10928;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String pow;
		StringBuilder powBuffer = new StringBuilder( 500000 );
		StringBuilder ansBuffer = new StringBuilder( 16384 );

		while ( ( pow = reader.readln() ) != null ) {
			powBuffer.setLength( 0 );
			if ( pow.charAt( 0 ) == '.' ) {
				break;
			}

			int len = pow.length();
			int limit = len / 2;
			boolean found = false;

			for ( int i = 1; i <= limit; ++i ) {
				powBuffer.append( pow.charAt( i - 1 ) );

				if ( len % i == 0 ) {
					if ( isPow( powBuffer.toString(), pow ) ) {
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

	private boolean isPow( String pow, String base ) {
		int idx = 0;
		int baseLen = base.length();
		int powLen = pow.length();

		while ( idx < baseLen ) {
			int next = base.indexOf( pow, idx );

			if ( next != idx ) {
				return false;
			}

			idx += powLen;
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
