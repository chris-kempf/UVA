package com.kempf.uva11576;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 1024 );
		StringBuilder scroller = new StringBuilder( 1024 );

		for ( int i = 0; i < cases; ++i ) {
			scroller.setLength( 0 );
			int len = reader.nextInt();
			int words = reader.nextInt();
			scroller.append( reader.next() );

			for ( int j = 0; j < words - 1; ++j ) {
				String next = reader.next();
				int scrollersz = scroller.length();
				String last = scroller.substring( scrollersz - len, scrollersz );
				boolean savedSome = false;

				for ( int start = 0; start < len; ++start ) {
					boolean matched = true;

					for ( int k = start; k < len; ++k ) {
						if ( last.charAt( k ) != next.charAt( k - start ) ) {
							matched = false;
							break;
						}
					}

					if ( matched ) {
						for ( int z = len - start; z < len; ++z ) {
							scroller.append( next.charAt( z ) );
						}

						savedSome = true;
						break;
					}
				}

				if ( !savedSome ) {
					scroller.append( next );
				}
			}

			buffer.append( scroller.length() ).append( '\n' );
		}

		System.out.print( buffer );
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
