package com.kempf.uva12467;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 256000 );
		StringBuilder tempBuffer = new StringBuilder( 128000 );

		for ( int i = 0; i < cases; ++i ) {
			magic( reader.readln().trim(), buffer, tempBuffer );
		}

		System.out.print( buffer );
	}

	private void magic( String text, StringBuilder buffer, StringBuilder tempBuffer ) {
		char[] m = text.toCharArray();
		int end = m.length - 1;
		String longest = "";
		tempBuffer.setLength( 0 );
		int lidx = 0;

		for ( int i = end; i >= 0; --i ) {
			if ( m[i] != m[lidx] ) {
				if ( lidx > 0 ) {
					while ( lidx > 0 ) {
						--lidx;
						tempBuffer.append( m[lidx] );
					}

					if ( tempBuffer.length() > longest.length() ) {
						longest = tempBuffer.toString();
					}
					++i;
				}

				lidx = 0;
				tempBuffer.setLength( 0 );
			} else {
				++lidx;
			}
		}

		tempBuffer.setLength( 0 );
		while ( lidx > 0 ) {
			--lidx;
			tempBuffer.append( m[lidx] );
		}

		if ( tempBuffer.length() > longest.length() ) {
			longest = tempBuffer.toString();
		}

		buffer.append( longest ).append( '\n' );
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ), 256000 );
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
